## ELITECO SDK

### 目录结构
- eliteco :
  - 包含api的所有发布版本和用于创建ELITECO Plugin的模板及相关依赖。
- samples:
  - 包含ELITECO Plugin示例,其中包括教程中提及的那些。
- envDeployment.sh
  - 在发布的ELITECO Plugin软件开发平台上进行开发无需运行该脚本。但若开发者在自己的ubuntu上开发，则需要先运行该脚本进行环境部署以安装必要的第三
  方依赖。
- install.sh:
  - 请先运行该脚本，用于在本地maven仓库中安装API和模板。
- newELICO.sh:
  - 脚本用来在user_elicos目录中快速创建ELITECO Plugin项目。
  
### 示例项目

#### myCircleMove

该示例项目定制了一个名为圆形轨迹(Circle)任务节点，通过设置圆心点和圆心周围点的个数可以为定制的圆形轨迹节点创建并插入含有指定个数路点子节点的
MoveP子节点.该示例项目主要用于展示如何通过ELITECO SDK开放的相关接口在任务节点定制中创建并组织内部节点实现较复杂的节点。开发者通过该示例可以
参考其中任务节点贡献中创建及组织Move、Waypoint节点的方式。详见ELITECO SDK中samples/cn.elibot.plugin.samples.myCircleMove示例项
目源码。

#### myComponent

该示例项目定制了一个名为插件组件(Component)导航栏贡献页面，页面中组织罗列了ELITECO SDK开放的UI组件。这些开发的UI组件接口，开发者可以
用于ELITECO Plugin项目中创建EliRobot机器人平台风格统一的UI组件。详见ELITECO SDK中<<CS_Elite插件软件开发教程>>第3.5章节或 
samples/cn.elibot.plugin.samples.myComponent示例项目源码。

#### myConfiguration

该示例项目定制了一个名为配置插件(Configuration Plugin)配置功能节点，可以在节点页面进行设置机器人位置、移动到目标点、设置数据、定义配置变量
等操作。开发者通过该示例可以参考其中配置节点定制流程、TCP和Frame等EliRobot机器人平台数据的获取、设置/移动到目标位置服务的使用、脚本写入及数
据管理等。详见 ELITECO SDK中<<CS_Elite插件软件开发教程>>第4章或 samples/cn.elibot.plugin.samples.myConfiguration示例项目源码。

#### myCounter

该示例项目定制了一个名为计数器(Counter)任务节点，可以在节点页面进行输入变量名称创建计数变量，该节点会自动计算其执行次数，同时该节点也附带了
基本节点、逻辑节点、移动节点的创建和操作示例。开发者通过该示例可以了解任务节点定制流程、任务变量创建、内部节点创建及操作方式等。详见
samples/cn.elibot.plugin.samples.myCounter示例项目源码。

#### myDaemon

该示例项目定制了一个名为Daemon插件(My Daemon)导航栏贡献，可以在功能页面输入消息内容并点击启动daemon程序，发送消息内容到web服务器，即可在
浏览器中通过输入ip及端口，查看到设置的消息。开发者通过该示例可以了解导航栏功能扩展流程、daemon程序贡献流程等。详见 ELITECO SDK中
<<CS_Elite插件软件开发教程>>第7章 或 samples/cn.elibot.plugin.samples.myDaemon示例项目源码。

#### myFunction

该示例项目定制了一个名为脚本函数插件(Function Plugin)配置功能节点，定制了两个脚本函数，并可以在节点页面通过勾选/取消勾选复选框来决定是否启
用这两个脚本函数(启用了的定制脚本函数会被写入到任务运行脚本的靠前部分，可以在任务中通过表达式或者脚本来调用)。开发者通过该示例可以了解脚本函数
定制。详见samples/cn.elibot.plugin.samples.myConfiguration示例项目源码。

#### myNavbar

该示例项目定制了一个名为"你好，世界"(Hello, World)导航栏贡献。开发者通过该示例可以了解导航栏功能扩展流程。详见 ELITECO SDK中
<<CS_Elite插件软件开发教程>>第6章 或 samples/cn.elibot.plugin.samples.myNavbar示例项目源码。

#### myToolIoLocker

该示例项目定制了一个名为IO Locker的配置功能节点及一个工具IO锁(可以定制该IO锁锁定/撤销锁定时工具IO相关数据)，可以在功能页面查看到定制的该IO
锁锁定/撤销锁定时工具IO相关数据状态。开发者通过该示例可以了解工具IO锁定制。详见 ELITECO SDK中<<CS_Elite插件软件开发教程>>第8.3.1章节 或 
samples/cn.elibot.plugin.samples.myConfiguration示例项目源码。
![IOlocker](../doc/images/iolocker.gif)