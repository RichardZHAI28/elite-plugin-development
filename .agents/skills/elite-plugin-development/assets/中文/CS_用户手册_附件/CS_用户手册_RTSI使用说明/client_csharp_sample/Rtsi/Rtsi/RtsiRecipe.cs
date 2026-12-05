using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Linq;
using System.Runtime.Intrinsics.Arm;
using System.Text;
using System.Threading.Tasks;

namespace Elite
{
    public class RtsiRecipe
    {
        public int recipe_id { get; protected internal set; }

        private List<Data> items = new List<Data>();

        public object? this[string name]
        { 
            set 
            {
                if (value == null) 
                { 
                    throw new ArgumentNullException("value");
                }
                for (int i = 0; i < items.Count(); i++)
                {
                    if (items[i].name == name)
                    {
                        Data data = items[i];
                        data.value = value;
                        items[i] = data;
                    }
                }
            }
            get 
            { 
                foreach (var item in items) 
                {
                    if (item.name == name) 
                    { 
                        return item.value;
                    }
                }
                return null;
            }
        }

        internal byte[] Convert2Bytes() 
        {
            int count = 0;
            List<byte[]> bytes_list = new List<byte[]>();
            for (int i = 0; i < items.Count(); i++)
            {
                if (items[i].value.GetType() == typeof(Int32))
                {
                    byte[] temp = BitConverter.GetBytes((Int32)items[i].value);
                    Array.Reverse(temp);
                    bytes_list.Add(temp);
                    count += sizeof(Int32);
                }
                else if (items[i].value.GetType() == typeof(UInt32))
                {
                    byte[] temp = BitConverter.GetBytes((UInt32)items[i].value);
                    Array.Reverse(temp);
                    bytes_list.Add(temp);
                    count += sizeof(UInt32);
                }
                else if (items[i].value.GetType() == typeof(Int32[]))
                {
                    Int32[] array = (Int32[])items[i].value;
                    foreach (var item in array)
                    {
                        byte[] temp = BitConverter.GetBytes((Int32)item);
                        Array.Reverse(temp);
                        bytes_list.Add(temp);
                        count += sizeof(Int32);
                    }
                }
                else if (items[i].value.GetType() == typeof(UInt32[]))
                {
                    UInt32[] array = (UInt32[])items[i].value;
                    foreach (var item in array)
                    {
                        byte[] temp = BitConverter.GetBytes((UInt32)item);
                        Array.Reverse(temp);
                        bytes_list.Add(temp);
                        count += sizeof(UInt32);
                    }
                }
                else if (items[i].value.GetType() == typeof(double))
                {
                    byte[] temp = BitConverter.GetBytes((double)items[i].value);
                    Array.Reverse(temp);
                    bytes_list.Add(temp);
                    count += sizeof(double);
                }
                else if (items[i].value.GetType() == typeof(double[]))
                {
                    double[] vector = (double[])items[i].value;
                    foreach (var item in vector)
                    {
                        byte[] temp = BitConverter.GetBytes((double)item);
                        Array.Reverse(temp);
                        bytes_list.Add(temp);
                        count += sizeof(double);
                    }
                }
                else if (items[i].value.GetType() == typeof(UInt64))
                {
                    byte[] temp = BitConverter.GetBytes((UInt64)items[i].value);
                    Array.Reverse(temp);
                    bytes_list.Add(temp);
                    count += sizeof(UInt64);
                }
                else if (items[i].value.GetType() == typeof(UInt16))
                {
                    byte[] temp = BitConverter.GetBytes((UInt16)items[i].value);
                    Array.Reverse(temp);
                    bytes_list.Add(temp);
                    count += sizeof(UInt16);
                }
                else if (items[i].value.GetType() == typeof(byte))
                {
                    byte[] temp = new byte[1] { (byte)items[i].value };
                    Array.Reverse(temp);
                    bytes_list.Add(temp);
                    count++;
                }
                else if (items[i].value.GetType() == typeof(bool))
                {
                    byte[] temp = new byte[1] { (byte)items[i].value };
                    Array.Reverse(temp);
                    bytes_list.Add(temp);
                    count++;
                }
            }
            byte[] result = new byte[count + 4];
            // 报文头
            Array.Copy(BitConverter.GetBytes((Int16)result.Length), 0, result, 0, sizeof(Int16));
            Array.Reverse(result, 0, 2);
            result[2] = (byte)Rtsi.RtsiCommand.RTSI_MSG_DATA_PACKAGE;
            // 配方ID
            result[3] = (byte)recipe_id;
            
            count = 4;
            
            foreach (var bytes_item in bytes_list) 
            {

                Array.Copy(bytes_item, 0, result, count, bytes_item.Length);
                count += bytes_item.Length;
            }
            return result;
        }
        
        internal bool SetType(string type_list) 
        {
            
            string[] typesArray = type_list.Split(',');
            if (typesArray.Length != items.Count() && items.Count() > 0) 
            { 
                return false;
            }
            if (items.Count() > 0)
            {
                for (int i = 0; i < typesArray.Length; i++)
                {
                    Data data = items[i];
                    object? value = NewValue(typesArray[i]);
                    if (value == null) 
                    {
                        string exceptionString = string.Format("Unknow data type: {0}", typesArray[i]);
                        throw new ArgumentException(exceptionString);
                    }
                    data.value = value;
                    items[i] = data;
                }
            }
            else 
            {
                for (int i = 0; i < typesArray.Length; i++)
                {
                    Data data = new Data();
                    object? value = NewValue(typesArray[i]);
                    if (value == null)
                    {
                        string exceptionString = string.Format("Unknow data type: {0}", typesArray[i]);
                        throw new ArgumentException(exceptionString);
                    }
                    data.value = value;
                    items.Add(data);
                }
            }
            
            return true;
        }
        private object? NewValue(string type) 
        { 
            switch (type) 
            {
                case "INT32":
                    return new Int32();
                case "UINT32":
                    return new UInt32();
                case "VECTOR6INT32":
                    return new Int32[6];
                case "VECTOR6UINT32":
                    return new UInt32[6];
                case "DOUBLE":
                    return new double();
                case "VECTOR3D":
                    return new double[3];
                case "VECTOR6D":
                    return new double[6];
                case "UINT64":
                    return new UInt64();
                case "UINT8":
                    return new byte();
                case "BOOL":
                    return new bool();
                case "UINT16":
                    return new UInt16();
                case "IN_USE":
                    return null;
                default: 
                    return null;
            }
        }
        internal bool SetName(string name_list)
        {
            string[] namesArray = name_list.Split(',');
            if (namesArray.Length != items.Count() && items.Count() > 0)
            {
                return false;
            }
            if (items.Count() > 0)
            {
                for (int i = 0; i < namesArray.Length; i++)
                {
                    Data data = items[i];
                    data.name = namesArray[i];
                    items[i] = data;
                }
            }
            else
            {
                for (int i = 0; i < namesArray.Length; i++)
                {
                    Data data = new Data();
                    data.name = namesArray[i];
                    items.Add(data);
                }
            }
            return true;
        }

        internal bool UpdateValue(byte[] buffer) 
        {
            int count = 1;
            for (int i = 0; i < items.Count(); i++)
            {
                if (items[i].value.GetType() == typeof(Int32))
                {
                    Data data = items[i];
                    Array.Reverse(buffer, count, sizeof(Int32));
                    data.value = BitConverter.ToInt32 (buffer, count);
                    items[i] = data;
                    count += sizeof(Int32);
                }
                else if (items[i].value.GetType() == typeof(UInt32))
                {
                    Data data = items[i];
                    Array.Reverse(buffer, count, sizeof(UInt32));
                    data.value = BitConverter.ToUInt32(buffer, count);
                    items[i] = data;
                    count += sizeof(UInt32);
                }
                else if (items[i].value.GetType() == typeof(Int32[]))
                {
                    Data data = items[i];
                    
                    Int32[] array = (Int32[])data.value;
                    for (int j = 0; j < array.Length; j++) 
                    {
                        Array.Reverse(buffer, count, sizeof(Int32));
                        array[j] = BitConverter.ToInt32(buffer, count);
                        count += sizeof(Int32);
                    }
                    
                }
                else if (items[i].value.GetType() == typeof(UInt32[]))
                {
                    Data data = items[i];
                    UInt32[] array = (UInt32[])data.value;
                    for (int j = 0; j < array.Length; j++) 
                    {
                        Array.Reverse(buffer, count, sizeof(UInt32));
                        data.value = BitConverter.ToUInt32(buffer, count);
                        count += sizeof(UInt32);
                    }
                    
                }
                else if (items[i].value.GetType() == typeof(double))
                {
                    Data data = items[i];
                    Array.Reverse(buffer, count, sizeof(double));
                    data.value = BitConverter.ToDouble(buffer, count);
                    items[i] = data;
                    count += sizeof(double);
                }
                else if (items[i].value.GetType() == typeof(double[]))
                {
                    double[] vector = (double[])items[i].value;
                    for (int j = 0; j < vector.Length; j++)
                    {
                        Array.Reverse(buffer, count, sizeof(double));
                        vector[j] = BitConverter.ToDouble(buffer, count);
                        count += sizeof(double);
                    }
                }
                else if (items[i].value.GetType() == typeof(UInt64))
                {
                    Data data = items[i];
                    Array.Reverse(buffer, count, sizeof(UInt64));
                    data.value = BitConverter.ToUInt64(buffer, count);
                    items[i] = data;
                    count += sizeof(UInt64);

                }
                else if (items[i].value.GetType() == typeof(UInt16))
                {
                    Data data = items[i];
                    Array.Reverse(buffer, count, sizeof(UInt16));
                    data.value = BitConverter.ToUInt16(buffer, count);
                    items[i] = data;
                    count += sizeof(UInt16);
                }
                else if (items[i].value.GetType() == typeof(byte))
                {
                    Data data = items[i];
                    data.value = buffer[count];
                    items[i] = data;
                    count++;
                }
                else if (items[i].value.GetType() == typeof(bool))
                {
                    Data data = items[i];
                    if (buffer[count] != 0)
                    {
                        data.value = true;
                    }
                    else 
                    {
                        data.value = false;
                    }
                    items[i] = data;
                    count++;
                }
            }
            return true;
        }

        

    }
    internal struct Data 
    {
        public string name;
        public object value;
    }
}
