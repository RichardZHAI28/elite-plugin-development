using System;
using System.Net;
using System.Net.Sockets;
using System.Runtime.InteropServices;
using System.Text;

namespace Elite
{
    public class Rtsi
    {
        private Socket? socket = null;
        private int socket_recive_timeout = 5000;
        private RtsiRecipe[] output_recipe = new RtsiRecipe[255];

        public bool Connect(string ip, int port = 30004)
        {
            socket = new Socket(AddressFamily.InterNetwork, SocketType.Stream, ProtocolType.Tcp);
            socket.Connect(ip, port);
            socket.NoDelay = true;
            return socket.Connected;
        }
        public void Disconnect()
        {
            socket?.Disconnect(true);
        }
        
        
        public bool? VersionCheck(UInt16 version = 1)
        {
            byte[] version_bytes = BitConverter.GetBytes(version);
            Array.Reverse(version_bytes);
            return (bool?)SendAndRecive(RtsiCommand.RTSI_MSG_REQUEST_PROTOCOL_VERSION, version_bytes);
        }

        public uint[]? GetControllerVersion() 
        {
            return (uint[]?)SendAndRecive(RtsiCommand.RTSI_MSG_GET_ELISERVER_VERSION);
        }

        public RtsiRecipe? SubscribeOutput(string names, double frequency)
        {
            byte[] payload = new byte[names.Length + sizeof(double)];
            byte[] frequency_bytes = BitConverter.GetBytes(frequency);
            
            Array.Reverse(frequency_bytes);
            Array.Copy(frequency_bytes, payload, frequency_bytes.Length);
            Array.Copy(Encoding.ASCII.GetBytes(names), 0, payload, frequency_bytes.Length, names.Length);
            RtsiRecipe? recipe = (RtsiRecipe?)SendAndRecive(RtsiCommand.RTSI_MSG_CONTROL_PACKAGE_SETUP_OUTPUTS, payload);
            if (recipe != null) 
            {
                recipe.SetName(names);
            }
            return recipe;
        }

        public RtsiRecipe? SubscribeInput(string names) 
        {

            RtsiRecipe? recipe = (RtsiRecipe?)SendAndRecive(RtsiCommand.RTSI_MSG_CONTROL_PACKAGE_SETUP_INPUTS, Encoding.ASCII.GetBytes(names));
            if (recipe != null) 
            { 
                recipe.SetName(names);
            }
            return recipe;
        }

        public bool Start() 
        {
            bool? result = (bool?)SendAndRecive(RtsiCommand.RTSI_MSG_CONTROL_PACKAGE_START);
            if (result == null) 
            {
                return false;
            }
            return (bool)result;
        }

        public bool Pause() 
        {
            bool? result = (bool?)SendAndRecive(RtsiCommand.RTSI_MSG_CONTROL_PACKAGE_PAUSE);
            if (result == null)
            {
                return false;
            }
            return (bool)result;
        }
        public async Task<RtsiRecipe?> GetOutputData() 
        {
            return (RtsiRecipe?)await ReceiveAllAsync(RtsiCommand.RTSI_MSG_DATA_PACKAGE);
        }

        public async Task<bool> SetInputData(RtsiRecipe recipe)
        {
            if (socket == null) 
            {
                return false;
            }
            if (await socket.SendAsync(recipe.Convert2Bytes(), SocketFlags.None) > 0)
            {
                return true;
            }
            else 
            {
                return false;
            }
        }
        public enum MessageType : byte
        {
            EXCEPTION_MESSAGE = 0,
            ERROR_MESSAGE = 1,
            WARNING_MESSAGE = 2,
            INFO_MESSAGE = 3
        };
        public async Task<bool> SendTextMessage(string message, string source, MessageType type)
        {
            if (socket == null) 
            {
                return false;
            }
            if (message.Length > byte.MaxValue || source.Length > byte.MaxValue) 
            {
                return false;
            }
            // 报文头(3字节) + 消息长度(1字节) + 消息 + 源长度(1字节) + 源 + 等级(1字节)
            byte[] send_buffer = new byte[3 + 1 + message.Length + 1 + source.Length + 1];
            Array.Copy(BitConverter.GetBytes((Int16)send_buffer.Length), 0, send_buffer, 0, sizeof(Int16));
            Array.Reverse(send_buffer, 0, sizeof(Int16));

            send_buffer[2] = (byte)RtsiCommand.RTSI_MSG_TEXT_MESSAGE;

            int count = 3;

            send_buffer[count] = (byte)message.Length;
            count++;
            Array.Copy(Encoding.ASCII.GetBytes(message), 0, send_buffer, count, message.Length);
            count += message.Length;

            send_buffer[count] = (byte)source.Length;
            count++;
            Array.Copy(Encoding.ASCII.GetBytes(source), 0, send_buffer, count, source.Length);
            count += source.Length;

            send_buffer[count] = (byte)type;

            int send_len = await socket.SendAsync(send_buffer, SocketFlags.None);
            if (send_len <= 0)
            {
                return false;
            }
            return true;
        }


        internal enum RtsiCommand : byte
        {
            RTSI_MSG_REQUEST_PROTOCOL_VERSION = (byte)'V',
            RTSI_MSG_GET_ELISERVER_VERSION = (byte)'v',
            RTSI_MSG_TEXT_MESSAGE = (byte)'M',
            RTSI_MSG_DATA_PACKAGE = (byte)'U',
            RTSI_MSG_CONTROL_PACKAGE_SETUP_OUTPUTS = (byte)'O',
            RTSI_MSG_CONTROL_PACKAGE_SETUP_INPUTS = (byte)'I',
            RTSI_MSG_CONTROL_PACKAGE_START = (byte)'S',
            RTSI_MSG_CONTROL_PACKAGE_PAUSE = (byte)'P',
        };
        private object? SendAndRecive(RtsiCommand cmd, byte[]? payload = null)
        {
            if (SendAll(cmd, payload) <= 0) 
            {
                return null;
            }
            return ReceiveAll(cmd);
        }
        private int SendAll(RtsiCommand cmd, byte[]? payload = null) 
        {
            if (socket == null)
            {
                return -1;
            }

            Int16 send_len = 3;
            if (payload != null)
            {
                send_len += (Int16)payload.Length;
            }
            byte[] send_buff = new byte[send_len];

            // 报文长度
            byte[] send_len_bytes = BitConverter.GetBytes(send_len);
            Array.Reverse(send_len_bytes);
            Array.Copy(send_len_bytes, send_buff, sizeof(Int16));
            
            // 报文类型
            send_buff[2] = (byte)cmd;

            // 报文具体内容
            if (payload != null)
            {
                Array.Copy(payload, 0, send_buff, 3, payload.Length);
            }
            try 
            {
                int result = socket.Send(new ArraySegment<byte>(send_buff), SocketFlags.None);
                return result;
            }
            catch 
            {
                return -1;
            }
        }

        private int Receive(byte[] buffer, int timeout) 
        {
            if (socket == null)
            {
                return -1;
            }
            socket.ReceiveTimeout = timeout;
            return socket.Receive(buffer);
        }

        private object? ReceiveAll(RtsiCommand cmd) 
        {
            if (socket == null)
            {
                return null;
            }
            byte[] head = new byte[3];
            while (true) 
            {
                try 
                {
                    if (Receive(head, socket_recive_timeout) != head.Length)
                    {
                        return null;
                    }
                }
                catch 
                { 
                    return null; 
                }
                Array.Reverse (head, 0, 2);
                Int16 len = BitConverter.ToInt16(head, 0);
                if (len <= 0 || head[2] == 0) 
                {
                    return null;
                }
                if (head[2] == (byte)cmd)
                {
                    byte[] match_buffer = new byte[len - head.Length];
                    try
                    {
                        if (Receive(match_buffer, socket_recive_timeout) == match_buffer.Length)
                        {
                            return BytesUnpack(cmd, match_buffer);
                        }
                        else 
                        {
                            return null;
                        }
                    }
                    catch 
                    {
                        return null;
                    }
                }
                else
                {
                    byte[] not_match_buffer = new byte[len - head.Length];
                    try
                    {
                        if (Receive(not_match_buffer, socket_recive_timeout) <= 0)
                        {
                            return null;
                        }
                    }
                    catch 
                    {
                        return null;
                    }
                }
            }
        }

        private async Task<object?> ReceiveAllAsync(RtsiCommand cmd) 
        {
            if (socket == null)
            {
                return null;
            }
            while (true) 
            {
                byte[] head = new byte[3];
                try 
                {
                    int recv_len = await socket.ReceiveAsync(head, SocketFlags.None);
                    if (recv_len != head.Length) 
                    {
                        return null;
                    }
                }
                catch
                {
                    return null;
                }
                Array.Reverse(head, 0, 2);
                Int16 len = BitConverter.ToInt16(head, 0);
                if (len <= 0 || head[2] == 0)
                {
                    return null;
                }
                if (head[2] == (byte)cmd)
                {
                    byte[] match_buffer = new byte[len - head.Length];
                    try
                    {
                        if (await socket.ReceiveAsync(match_buffer, SocketFlags.None) == match_buffer.Length)
                        {
                            return BytesUnpack(cmd, match_buffer);
                        }
                        else
                        {
                            return null;
                        }
                    }
                    catch
                    {
                        return null;
                    }
                }
                else
                {
                    byte[] not_match_buffer = new byte[len - head.Length];
                    try
                    {
                        if (await socket.ReceiveAsync(not_match_buffer, SocketFlags.None) == not_match_buffer.Length)
                        {
                            return null;
                        }
                    }
                    catch
                    {
                        return null;
                    }
                }

            }
            

        }



        private object? BytesUnpack(RtsiCommand cmd, byte[] buffer) 
        { 
            switch (cmd) 
            { 
                case RtsiCommand.RTSI_MSG_REQUEST_PROTOCOL_VERSION:
                    return VersionCheckUnPack(buffer);
                case RtsiCommand.RTSI_MSG_GET_ELISERVER_VERSION:
                    return ControllerVersionUnpack(buffer);
                case RtsiCommand.RTSI_MSG_CONTROL_PACKAGE_SETUP_OUTPUTS: 
                    return SubscribeUnpack(buffer, RtsiCommand.RTSI_MSG_CONTROL_PACKAGE_SETUP_OUTPUTS);
                case RtsiCommand.RTSI_MSG_CONTROL_PACKAGE_SETUP_INPUTS:
                    return SubscribeUnpack(buffer, RtsiCommand.RTSI_MSG_CONTROL_PACKAGE_SETUP_INPUTS);
                case RtsiCommand.RTSI_MSG_CONTROL_PACKAGE_START:
                    return StartUnpack(buffer);
                case RtsiCommand.RTSI_MSG_CONTROL_PACKAGE_PAUSE:
                    return PauseUnpack(buffer);
                case RtsiCommand.RTSI_MSG_DATA_PACKAGE:
                    return DataRecipeUnpack(buffer);
                default: return null;
            }
            
        }

        private bool VersionCheckUnPack(byte[] buffer) 
        {
            if (buffer[0] > 0)
            {
                return true;
            }
            else
            {
                return false;
            }
        }

        private uint[] ControllerVersionUnpack(byte[] buffer)
        {
            uint[] version = new uint[4];
            Array.Reverse(buffer, 0, 4);
            Array.Reverse(buffer, 4, 4);
            Array.Reverse(buffer, 8, 4);
            Array.Reverse(buffer, 12, 4);
            version[0] = BitConverter.ToUInt32(buffer, 0);
            version[1] = BitConverter.ToUInt32(buffer, 4);
            version[2] = BitConverter.ToUInt32(buffer, 8);
            version[3] = BitConverter.ToUInt32(buffer, 12);
            return version;
        }

        private RtsiRecipe SubscribeUnpack(byte[] buffer, RtsiCommand cmd) 
        {
            int recipe_id = buffer[0];
            byte[] types_bytes = new byte[buffer.Length - 1];
            Array.Copy(buffer, 1, types_bytes, 0, types_bytes.Length);
            string types = Encoding.ASCII.GetString(types_bytes);
            RtsiRecipe result = new RtsiRecipe();
            result.SetType(types);
            result.recipe_id = recipe_id;
            if (cmd == RtsiCommand.RTSI_MSG_CONTROL_PACKAGE_SETUP_OUTPUTS) 
            {
                output_recipe[recipe_id] = result;
            }
            return result;
        }

        private bool StartUnpack(byte[] buffer) 
        {
            if (buffer[0] != 0)
            {
                return true;
            }
            else
            {
                return false;
            }
        }

        private bool PauseUnpack(byte[] buffer) 
        {
            if (buffer[0] != 0)
            {
                return true;
            }
            else
            {
                return false;
            }
        }

        private RtsiRecipe? DataRecipeUnpack(byte[] buffer) 
        {
            int recipe_id = buffer[0];
            if (output_recipe[recipe_id] == null) 
            {
                return null;
            }
            if (output_recipe[recipe_id].UpdateValue(buffer) == false)
            {
                return null;
            }
            else
            {
                return output_recipe[recipe_id];
            }
        }

    }
}