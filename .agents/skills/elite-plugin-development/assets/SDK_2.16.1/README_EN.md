## ELITECO SDK

### Directories
- eliteco :
  
  - Includes all releases of the api, templates and dependencies for creating the ELITECO Plugin 
  
- samples:
  
  - Includes the examples of the ELITECO Plugin, among which are some mentioned in the tutorial

- envDeployment.sh
  
  - The plugin software can be developed without running the script on the released ELITECO Plugin software developmemt platform. However, it is necessary to run the script to deploy the environment for the installation of a third dependency before the development if the developers expect to develop on their own ubuntu. 
  
- install.sh:
  
  - Please run the script used to install the API and templates in the local maven warehouse first. 
  
- newELICO.sh:
  
  - The script is used for quickly creating a new ELITECO Plugin project in the directory user_elicos. 

### Samples

#### myCircleMove

The sample customizes a task node named Circle. The MoveP sub-node containing the specified sub-nodes of the waypoints can be created and inserted for the task node named Circle by setting the numbers of the center points and the points around the center of the circle. The sample demonstrates how to create and set up the internal nodes to achieve the complex nodes in the task node customization with the help of the available interfaces of the ELITECO SDK. The developer can refer to the methods for creating and set up the Move and Waypoint nodes in the task node contribution. See ELITECO SDK samples/cn.elibot.plugin.samples.myCircleMove. 

#### myComponent

The sample customizes a navigation bar contribution named Component. It lists the available UI components of the ELITECO SDK. The UI component interface can be used in the ELITECO Plugin project to create an UI component with the same style as those on the EliRobot platform. See Chapter 3.5 in the CS_ElitePluginSoftwareDevelopmentTutorial or samples/cn.elibot.plugin.samples.myComponent.

#### myConfiguration

The sample customizes a configuration node titled Configuration Plugin. The developer can set the position of the robot, move to the target point, set up the data and define the configurable variable in this node page. With the sample, the developer can understand how to customize the configuration node, how to get the data (e.g. TCP and Frame data) on the EliRobot platform, how to use the service of setting or moving to the target position, how to write a script and how to manage the data. See Chapter 4 in the CS_ElitePluginSoftwareDevelopmentTutorial or samples/cn.elibot.plugin.samples.myConfiguration.

#### myCounter

The sample customizes a task node titled Counter. The developer can enter the variable names and create the counter variables in this node page. The node will automatically calculate the number of the executions and come with the creation of the basic node, the logic node and the movement node, as well as the examples of the operations. With the sample, the developer can have a knowledge of the the task node customization process, the creation of the task variables and the internal nodes and the operating modes. See samples/cn.elibot.plugin.samples.myCounter.

#### myDaemon

The sample customizes a navigation bar contribution named My Daemon. The developer can type the messages and start the daemon program by clicking. When the messages are sent to the web server, the developer can view the messages by entering an ip address and the port numbers. With the sample, the developer can understand the extended process of the navigation bar and the daemon program contribution process. See Chapter 7 in the CS_ElitePluginSoftwareDevelopmentTutorial or samples/cn.elibot.plgin.samples.myDaemon.

#### myFunction

The sample customizes a configuration node named Function Plugin. It customizes two script functions and determines if the two script functions are enabled or disabled by selecting the "Tick/Untick" check box. The enabled script function will be written to the front part of the task scripts and called in the task with the expressions or scripts. With the sample, the developer can understand the cutomization of the script functions. See samples/cn.elibot.plugin.samples.myConfiguration.

#### myNavbar

The sample customizes a navigation bar contribution named Hello, World. With the sample, the developer can understand the extended process of the navigation bar. See Chapter 6 in the CS_ElitePluginSoftwareDevelopmentTutorial or samples/cn.elibot.plugin.samples.myNavbar.

#### myToolIoLocker

The sample customizes a configuration node named IO Locker and a tool IO locker (which can customize the tool IO data when being in or out of the tool IO control). The developer can view the data state of the tool IO whether it is locked or unlocked. With the sample, the developer can understand the cutomization of the tool IO locker. See Chapter 8.3.1 in the CS_ElitePluginSoftwareDevelopmentTutorial orsamples/cn.elibot.plugin.samples.myConfiguration.

![IOlocker](../doc/images/iolocker.gif)