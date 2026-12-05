using Elite;

Rtsi rtsi = new Rtsi();
rtsi.Connect("192.168.51.25");

Console.WriteLine("Version check: {0}", rtsi.VersionCheck());

uint[]? controller_version = rtsi.GetControllerVersion();

if (controller_version != null)
{
    Console.WriteLine("Major Version: {0}", controller_version[0]);
    Console.WriteLine("Minor Version: {0}", controller_version[1]);
    Console.WriteLine("Bugfix Version: {0}", controller_version[2]);
    Console.WriteLine("Build Version: {0}", controller_version[3]);
}

RtsiRecipe? timestamp_recipe = rtsi.SubscribeOutput("timestamp", 250);
RtsiRecipe? joint_recipe = rtsi.SubscribeOutput("actual_joint_positions,actual_joint_speeds", 250);
// Button Action subscriptions are available on controller v2.16.1 or later.
// Changed input values below are persisted by the controller; repeated equal values do not write the file again.
RtsiRecipe? button_recipe = rtsi.SubscribeOutput(
    "tool_button_status_bits,tool_button_press_actions,tool_button_double_actions," +
    "tp_freedrive_button_status_bits,tp_freedrive_button_press_action,tp_freedrive_button_double_action",
    250);
RtsiRecipe? in_recipe = rtsi.SubscribeInput(
    "speed_slider_mask,speed_slider_fraction,tool_button_press_actions,tool_button_double_actions," +
    "tp_freedrive_button_press_action,tp_freedrive_button_double_action");

if (in_recipe == null || timestamp_recipe == null || joint_recipe == null || button_recipe == null)
{
    Console.WriteLine("Subscribe Fail");
    return;
}

Console.WriteLine("Start: {0}", rtsi.Start());


in_recipe["speed_slider_mask"] = 1;
in_recipe["tool_button_press_actions"] = (byte)0x01;
in_recipe["tool_button_double_actions"] = (byte)0x30;
in_recipe["tp_freedrive_button_press_action"] = (byte)1;
in_recipe["tp_freedrive_button_double_action"] = (byte)0;
double speed_slider_fraction = 0;


for (int i = 0; i < 1000; i++)
{
    in_recipe["speed_slider_fraction"] = speed_slider_fraction;
    speed_slider_fraction += 0.001;
    await rtsi.SetInputData(in_recipe);
    RtsiRecipe? recv_recipe = await rtsi.GetOutputData();
    if (recv_recipe != null) 
    {
        if (recv_recipe.recipe_id == joint_recipe.recipe_id)
        {
            double[]? pos = (double[]?)recv_recipe["actual_joint_positions"];
            double[]? vel = (double[]?)recv_recipe["actual_joint_speeds"];
            if (pos != null && vel != null) 
            {
                Console.WriteLine($"Joint position: {pos[0]}, {pos[1]}, {pos[2]}, {pos[3]}, {pos[4]}, {pos[5]}");
                Console.WriteLine($"Joint speed: {vel[0]}, {vel[1]}, {vel[2]}, {vel[3]}, {vel[4]}, {vel[5]}");
            }
            
        }
        else if (recv_recipe.recipe_id == timestamp_recipe.recipe_id) 
        {
            Console.WriteLine($"Timestamp: {recv_recipe["timestamp"]}");
        }
        else if (recv_recipe.recipe_id == button_recipe.recipe_id)
        {
            Console.WriteLine($"tool_button_status_bits: {recv_recipe["tool_button_status_bits"]}");
            Console.WriteLine($"tool_button_press_actions: {recv_recipe["tool_button_press_actions"]}");
            Console.WriteLine($"tool_button_double_actions: {recv_recipe["tool_button_double_actions"]}");
            Console.WriteLine($"tp_freedrive_button_status_bits: {recv_recipe["tp_freedrive_button_status_bits"]}");
            Console.WriteLine($"tp_freedrive_button_press_action: {recv_recipe["tp_freedrive_button_press_action"]}");
            Console.WriteLine($"tp_freedrive_button_double_action: {recv_recipe["tp_freedrive_button_double_action"]}");
        }
        
    }
}

await rtsi.SendTextMessage("Message", "C# Client", Rtsi.MessageType.INFO_MESSAGE);


Console.WriteLine("Pause: {0}", rtsi.Pause());


rtsi.Disconnect();
