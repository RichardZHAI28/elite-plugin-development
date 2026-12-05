#include "Rtsi.hpp"
#include <chrono>
#include <iostream>
#include <memory>
#include <thread>


int main(int argv, char **argc) {
    if (argv < 2) {
        std::cout << "Must input IP address" << std::endl;
        return -1;
    }
    std::unique_ptr<Rtsi> rt = std::make_unique<Rtsi>();
    if(!rt->connect(argc[1])) {
        std::cout << "Connect fail" << std::endl;
        return -1;
    }
    if(!rt->versionCheck()) {
        std::cout << "Version check fail" << std::endl;
        return -1;
    }
    // Button Action subscriptions are available on controller v2.16.1 or later.
    // Changed input values below are persisted by the controller; repeated equal values do not write the file again.
    Rtsi::DataRecipePtr out_recipe1 = rt->outputSubscribe(
        "payload_mass,payload_cog,tool_button_status_bits,tool_button_press_actions,"
        "tool_button_double_actions,tp_freedrive_button_status_bits,tp_freedrive_button_press_action,"
        "tp_freedrive_button_double_action",
        250);
    Rtsi::DataRecipePtr out_recipe2 = rt->outputSubscribe("timestamp,actual_joint_positions", 125);
    Rtsi::DataRecipePtr input_recipe = rt->inputSubscribe(
        "speed_slider_mask,speed_slider_fraction,tool_button_press_actions,tool_button_double_actions,"
        "tp_freedrive_button_press_action,tp_freedrive_button_double_action");
    rt->sendTextMessage("New RTSI Connect", "RTSI CPP Client", Rtsi::MessageType::INFO_MESSAGE);
    rt->start();
    double speed_slider_fraction = 0;
    while (speed_slider_fraction < 1) {
        (*input_recipe)["speed_slider_mask"].value.u_32 = 1;
        (*input_recipe)["speed_slider_fraction"].value.d_64 = speed_slider_fraction;
        (*input_recipe)["tool_button_press_actions"].value.u_8 = 0x01;
        (*input_recipe)["tool_button_double_actions"].value.u_8 = 0x30;
        (*input_recipe)["tp_freedrive_button_press_action"].value.u_8 = 1;
        (*input_recipe)["tp_freedrive_button_double_action"].value.u_8 = 0;
        rt->sendInputData(input_recipe);
        Rtsi::DataRecipePtr& recipe = rt->getOutputDataToRecipe();
        if (recipe->getID() == out_recipe1->getID()) {
            std::cout << "Recipe 1:" << std::endl;
            std::cout << "\tpayload_mass: " << (*recipe)["payload_mass"].value.d_64 << std::endl;
            std::cout << "\tpayload_cog: ";
            for (size_t i = 0; i < 3; i++) {
                std::cout << (*recipe)["payload_cog"].value.v3d[i] << "\t";
            }
            std::cout << std::endl;
            std::cout << "\ttool_button_status_bits: "
                      << static_cast<unsigned int>((*recipe)["tool_button_status_bits"].value.u_8) << std::endl;
            std::cout << "\ttool_button_press_actions: "
                      << static_cast<unsigned int>((*recipe)["tool_button_press_actions"].value.u_8) << std::endl;
            std::cout << "\ttool_button_double_actions: "
                      << static_cast<unsigned int>((*recipe)["tool_button_double_actions"].value.u_8) << std::endl;
            std::cout << "\ttp_freedrive_button_status_bits: "
                      << static_cast<unsigned int>((*recipe)["tp_freedrive_button_status_bits"].value.u_8) << std::endl;
            std::cout << "\ttp_freedrive_button_press_action: "
                      << static_cast<unsigned int>((*recipe)["tp_freedrive_button_press_action"].value.u_8) << std::endl;
            std::cout << "\ttp_freedrive_button_double_action: "
                      << static_cast<unsigned int>((*recipe)["tp_freedrive_button_double_action"].value.u_8)
                      << std::endl;
        } else if (recipe->getID() == out_recipe2->getID()) {
            std::cout << "Recipe 2:" << std::endl;
            std::cout << "\ttimestamp: " << (*recipe)["timestamp"].value.d_64 << std::endl;
            std::cout << "\tpayload_cog: ";
            for (size_t i = 0; i < 6; i++) {
                std::cout << (*recipe)["actual_joint_positions"].value.v6d[i] << "\t";
            }
            std::cout << std::endl;
        }
        std::this_thread::sleep_for(std::chrono::milliseconds(4));
        speed_slider_fraction += 0.001;
    }
    rt->pause();
    rt->disconnect();

    return 0;
}
