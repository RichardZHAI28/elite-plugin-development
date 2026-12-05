# 一、简介
RTSI 全称为实时数据交互(Real-Time Synchronization Interface), 该协议提供了标准的TCP/IP链接, 用于与外部程序进行实时的数据交互。  
交互的数据内容例如：  

- 输出：机器人输出整型寄存器的值、末端负载等
- 输入：机器人浮点输入寄存器、数字输入IO的状态设置  

RTSI 分为协议检查、设置、同步循环三个步骤。因为协议是会迭代更新的，所以当 RTSI 客户端接入时需要首先进行协议版本的校验，以确定是否可以继续进行通信。注意：目前为第一版协议，协议为版本为1。在版本校验可以通信后，需要设置所需要订阅的变量。最后发送启动信号就可以开始通信。  
当链接到 RTSI 服务端时，客户端负责设置要订阅的变量。客户端可以订阅输入或输出可订阅项的任意组合。为此，客户端需要向服务端发送需要订阅的变量名，这些变量名必须是下文中“订阅项”章节所列举的名称。在接收到客户端所发送的订阅请求后，服务端将会回复变量类型的列表。当完成设置后，发送开始信号，服务端就会开始同步循环，需要暂停同步循环时，发送暂停信号即可。  
当开始同步循环后，服务端将会按照客户端请求的顺序发送数据。如果需要改变值时，客户端按照订阅时的顺序，将数据进行二进制序列化后发送。  
所有的数据包都有统一的结构，都为报文头+报文内容的形式（有的数据包不需要报文内容）。在“协议检查”和“设置”这两个步骤中，存在回复报文，而“同步循环”步骤中却没有回复报文。注意在所有数据包中“消息数据包”可在任意时刻发送和接收。RTSI 的网络端口为30004。

# 二、主要功能
- 输出订阅：客户端向 RTSI 服务端发送输出订阅项并发送开始信号后，服务端将按照客户端所指定的频率周期性发送所订阅的数据。
- 输入订阅：客户端向 RTSI 服务端发送输出订阅项并发送开始信号后，客户端可以向服务端发送订阅的变量的值，服务端将会把这些值设置到机器人中。
- 消息传输：任何时刻，RTSI 的客户端和服务端都可以向对方发送普通消息、警告消息、异常消息、错误消息。
- 客户端运行环境：可以为任意的外部链接程序。

# 三、订阅项

## 1.输入订阅

| 名称 | 类型 | 说明 |
| :---: | :---: | :---: |
| speed_slider_mask | UINT32 | 速度调整滑块的使能与禁用。0为禁用，1为使能。其余值无效。 |
| speed_slider_fraction | DOUBLE | 新的速度百分比，范围：[0.001-1]。其余值无效。 |
| standard_digital_output_mask | UINT16 | 使能RTSI标准数字IO输出设置。只有当该值的某个bit设置为1时，才能通过 standard_digital_output 设置对应的IO。 |
| standard_digital_output | UINT16 | 设置标准数字IO输出，每一个 bit 代表一个 IO 。需要设置 standard_digital_output_mask 对应的 bit。 |
| configurable_digital_output_mask | UINT8 | 使能RTSI可配置数字IO输出设置。只有当该值的某个bit设置为1时，才能通过 configurable_digital_output 设置对应的IO。 |
| configurable_digital_output | UINT8 | 设置可配置数字IO输出，每一个 bit 代表一个IO。需要设置 configurable_digital_output_mask 对应的 bit。 |
| standard_analog_output_mask | UINT8 | 使能RTSI标准模拟输出设置。0-1bits ：标准模拟输出0设置使能（bit 0），标准模拟输出1设置使能（bit 1）。当该值大于3时设置无效。 |
| standard_analog_output_type | UINT8 | 标准模拟输出模式，0-1bits：标准模拟输出0类型（bit 0），标准模拟输出1类型（bit 1）。0: 电流模式；1: 电压模式。当该值大于3时设置无效。 |
| standard_analog_output_0 | DOUBLE | <sup>*1</sup>主板标准模拟输出0等级，范围：[0-1]。超出范围时设置无效。|
| standard_analog_output_1 | DOUBLE | <sup>*1</sup>主板标准模拟输出1等级，范围：[0-1]。超出范围时设置无效。|
| tool_digital_output_mask | UINT8  | 使能RTSI工具IO输出设置。只有当该值的某个bit设置为1时，才能通过 tool_digital_output 设置对应的IO。 |
| tool_digital_output      | UINT8  | 设置工具数字IO输出，每一个 bit 代表一个 IO 。需要设置 tool_digital_output_mask 对应的 bit。 |
| tool_button_press_actions | UINT8 | 工具按钮按下动作打包值。bits0-3 = 工具按钮1按下动作，bits4-7 = 工具按钮2按下动作。有效值：0 = none，1 = freedrive_hold。自控制器 v2.16.1 起支持。 |
| tool_button_double_actions | UINT8 | 工具按钮双击动作打包值。bits0-3 = 工具按钮1双击动作，bits4-7 = 工具按钮2双击动作。有效值：0 = none，2 = freedrive_toggle，3 = unlock_protective_stop。自控制器 v2.16.1 起支持。 |
| tp_freedrive_button_press_action | UINT8 | 示教器拖动按钮按下动作。有效值：0 = none，1 = freedrive_hold。自控制器 v2.16.1 起支持。 |
| tp_freedrive_button_double_action | UINT8 | 示教器拖动按钮双击动作。v1 仅接受 0 = none；其他值会被拒绝并保持当前配置不变。自控制器 v2.16.1 起支持。 |
| external_force_torque | VECTOR6D | 用于向系统内输入外部力传感器数据。这个数据在 ft_rtsi_input_enable 设置为true的时候生效。 |
| input_bit_registers0_to_31 | UINT32 | 输入布尔寄存器0~31。<br> 每一个 bit 代表了对应位置寄存器的值，例如：第 0 位代表了布尔寄存器0的值。<br> 将保留给现场总线等扩展。 |
| input_bit_registers32_to_63 | UINT32 | 输入布尔寄存器32~63。 <br> 每一个 bit 代表了对应位置寄存器的值，例如：第 0 位代表了布尔寄存器32的值。<br> 将保留给现场总线等扩展。 |
| input_bit_registerX(64-127) | BOOL | 输入布尔寄存器。 <br> X：[64 ~ 127] - 可以被外部的RTSI客户端使用。 |
| input_int_registerX(0-47) | INT32 | 输入整型寄存器。 <br> X：[0 ~ 23] - 将保留给现场总线等扩展。 <br> X：[24 ~ 47] - 可以被外部的RTSI客户端使用。 |
| input_double_registerX(0-47) | DOUBLE | 输入浮点寄存器。<br> X：[0 ~ 23] - 将保留给现场总线等扩展。 <br> X：[24 ~ 47] - 可以被外部的RTSI客户端使用。 |

按钮 Action 输入说明：

- 工具按钮 1 是末端蓝色按钮，工具按钮 2 是末端绿色按钮。
- 同一按钮不能同时配置 `press_action=freedrive_hold` 和 `double_action=freedrive_toggle`。
- `tool_button_press_actions` 或 `tool_button_double_actions` 中任一按钮的值、组合不合法时，整次打包值写入均被拒绝，两个工具按钮保持原配置。
- 每次合法且实际发生的 Button Action 变化都由 EliServer 在控制器上持久化；重复写入已同步的相同值不会再次写文件，RTSI 客户端断开也不会重置配置。RTSI 不提供单次持久化确认；双按钮打包写入中，如果按钮 1 保存后按钮 2 遇到文件错误，按钮 1 可能保留新值，按钮 2 保留原值。控制器重新启动后，EliServer 加载持久化配置；输出订阅返回当前配置。

> *1: 该变量设置的是一个百分比，模拟输出值 = (max - min) * 等级 + min。例如：等级设置为0.5，电流模式，则输出的电流 = (0.02 - 0.004) * 0.5 + 0.004
> *1: 电压范围：0-10v。电流范围：0.004-0.02A

## 2.输出订阅

| 名称 | 类型 | 说明 |
| :---: | :---: | :---: |
| payload_mass | DOUBLE | 末端负载，单位：kg |
| payload_cog | VECTOR3D | 末端负载重心，单位：米 |
| script_control_line | UINT32 | 运行的脚本行号 |
| timestamp | DOUBLE | 机器人启动至此刻的时间，单位：秒 |
| target_joint_positions | VECTOR6D | 目标关节位置，单位：弧度 |
| target_joint_speeds | VECTOR6D | 目标关节速度，单位：弧度/秒 |
| actual_joint_torques | VECTOR6D | 实际关节力矩，单位：牛·米 |
| actual_joint_positions | VECTOR6D | 实际关节位置，单位：弧度 |
| actual_joint_speeds | VECTOR6D | 实际关节速度，单位：弧度/秒 |
| actual_joint_current | VECTOR6D | 实际关节电流，单位：A |
| actual_TCP_pose | VECTOR6D | 实际TCP位姿，位置单位：米，姿态单位：弧度 |
| actual_TCP_speed | VECTOR6D | 实际TCP速度，线速度单位：米/秒，角速度单位：弧度/秒 |
| target_TCP_pose | VECTOR6D | TCP的目标位姿，位置单位：米，姿态单位：弧度 |
| target_TCP_speed | VECTOR6D | TCP的目标速度，线速度单位：米/秒，角速度单位：弧度/秒 |
| actual_digital_input_bits | UINT32 | 所有数字输入IO的位值。从低位到高位依次代表DDDDDDDDDDDDDDDDCCCCCCCCTTTTxxxx。D为数字输入io，C为可配置输入io，T为工具输入io，x无效位。 |
| joint_temperatures | VECTOR6D | 关节温度，单位：摄氏度 |
| robot_mode | INT32 | [机器人模式](./explain/robot_mode.html) |
| joint_mode | VECTOR6INT32 | [机器人关节模式](./explain/joint_mode.html) |
| safety_mode | INT32 | [主板安全模式](./explain/safety_mode.html) |
| safety_status | INT32 | [安全状态](./explain/safety_mode.html) |
| speed_scaling | DOUBLE | 机器人程序运行真实速度比例，范围: [0.02-1.0] |
| target_speed_fraction | DOUBLE | 机器人程序运行目标速度比例限制，范围：[0.001-1.0] |
| actual_robot_voltage | DOUBLE | 机器人电压，单位：V |
| actual_robot_current | DOUBLE | 机器人电流，单位：A |
| actual_digital_output_bits | UINT32 | 所有数字输出IO的位值。从低位到高位依次代表DDDDDDDDDDDDDDDDCCCCCCCCTTTTxxxx.D为数字输出io，C为可配置输出io，T为工具输出io，x无效位。 |
| runtime_state | UINT32 | 程序状态。1：运行；2：暂停；3：停止 |
| elbow_position | VECTOR3D | 机器人肘部实时位置，单位：米 |
| robot_status_bits | UINT32 | Bits 0-3: 电源是否打开(bit 0) , 程序是否运行(bit 1) , 自由驱动按钮是否按下(bit 2) |
| safety_status_bits | UINT32 | Bits 0-7: 正常模式(bit 0) , 缩减模式(bit 1) , 保护停止(bit 2) , 恢复模式(bit 3) , 防护停止(bit 4) , 系统急停(bit 5) , 机器人急停(bit 6) , 急停(bit 7) |
| analog_io_types | UINT32 | 模拟IO类型。Bits 0-3: 模拟输入0(bit 0) , 模拟输入1(bit 1) , 模拟输出0(bit 2) , 模拟输出1(bit 3)。0: 电流模式；1: 电压模式。 |
| standard_analog_input0 | DOUBLE | 主板标准模拟输入IO中的模拟量数值0，单位：A或V |
| standard_analog_input1 | DOUBLE | 主板标准模拟输入IO中的模拟量数值1，单位：A或V |
| standard_analog_output0 | DOUBLE |  主板标准模拟输出IO中的模拟量数值0，单位：A或V |
| standard_analog_output1 | DOUBLE |  主板标准模拟输出IO中的模拟量数值1，单位：A或V |
| io_current | DOUBLE | 主板IO电流，单位：A |
| tool_mode | UINT32 | [工具模式](./explain/tool_mode.html) |
| tool_analog_input_types | UINT32 | 工具模拟输入IO模式，0：电流模式，1：电压模式 |
| tool_analog_output_types | UINT32 | 工具模拟输出IO模式，0：电流模式，1：电压模式 |
| tool_analog_input | DOUBLE | 工具模拟输入值，范围：电流模式[0.004-0.02]A， 电压模式[0-10]V |
| tool_analog_output | DOUBLE | <sup>*1</sup>工具模拟输出等级,工具模拟输出等级，范围: [0-1] |
| tool_output_voltage | DOUBLE | 工具48v电压数值，单位：V |
| tool_output_current | DOUBLE | 工具输出电流，单位：A |
| tool_temperature | DOUBLE | 工具温度，单位：摄氏度 |
| tool_button_status_bits | UINT8 | 工具按钮状态位。bit0 = 按钮1按下，bit1 = 按钮2按下，bit2 = 按钮1拖动请求激活，bit3 = 按钮2拖动请求激活；bits4-7 保留且固定为 0。该值为按订阅频率采样的状态快照，不承载事件信息。自控制器 v2.16.1 起支持。 |
| tool_button_press_actions | UINT8 | 工具按钮按下动作打包值。bits0-3 = 工具按钮1按下动作，bits4-7 = 工具按钮2按下动作；输出当前配置。自控制器 v2.16.1 起支持。 |
| tool_button_double_actions | UINT8 | 工具按钮双击动作打包值。bits0-3 = 工具按钮1双击动作，bits4-7 = 工具按钮2双击动作；输出当前配置。自控制器 v2.16.1 起支持。 |
| tp_freedrive_button_status_bits | UINT8 | 示教器拖动按钮状态位。bit0 = 按下，bit1 = 拖动请求激活；bits2-7 保留且固定为 0。该值为按订阅频率采样的状态快照，不承载事件信息。自控制器 v2.16.1 起支持。 |
| tp_freedrive_button_press_action | UINT8 | 示教器拖动按钮按下动作；输出当前配置。自控制器 v2.16.1 起支持。 |
| tp_freedrive_button_double_action | UINT8 | 示教器拖动按钮双击动作；输出当前配置，v1 固定为 0 = none。自控制器 v2.16.1 起支持。 |
| actual_TCP_force | VECTOR6D | TCP的末端力（减去由负载引起的力数据） |
| ft_raw_wrench | VECTOR6D | TCP的末端力原始数据 |
| output_bit_registers0_to_31 | UINT32 | 输出布尔寄存器的值0~31 |
| output_bit_registers32_to_63 | UINT32 | 输出布尔寄存器的值32~63 |
| tool_digital_mode | UINT8 | 当前工具输出模式。0:：单针模式；1：双针模式1，0、1可用；2：双针模式2，2、3可用；3：三针模式 |
| tool_digital0_mode | UINT8 | 工具数字IO 0的模式。bit 0：是否使能；bit 1：0为输入，1为输出；bit 2~3：00为推拉模式，10为PNP，01为NPN |
| tool_digital1_mode | UINT8 | 工具数字IO 1的模式。bit 0：是否使能；bit 1：0为输入，1为输出；bit 2~3：00为推拉模式，10为PNP，01为NPN |
| tool_digital2_mode | UINT8 | 工具数字IO 2的模式。bit 0：是否使能；bit 1：0为输入，1为输出；bit 2~3：00为推拉模式，10为PNP，01为NPN |
| tool_digital3_mode | UINT8 | 工具数字IO 3的模式。bit 0：是否使能；bit 1：0为输入，1为输出；bit 2~3：00为推拉模式，10为PNP，01为NPN |
| input_bit_registers0_to_31 | UINT32 | 输入布尔寄存器0~31。<br> 每一个 bit 代表了对应位置寄存器的值，例如：第 0 位代表了布尔寄存器0的值。<br> 将保留给现场总线等扩展。 |
| input_bit_registers32_to_63 | UINT32 | 输入布尔寄存器32~63。<br> 每一个 bit 代表了对应位置寄存器的值，例如：第 0 位代表了布尔寄存器32的值。<br> 将保留给现场总线等扩展。 |
| output_bit_registerX(64-127) | BOOL | 布尔输出寄存器。 <br> X：[64 ~ 127] - 可以被外部的RTSI客户端使用。 |
| output_int_registerX(0-47) | INT32 | 整型输出寄存器。<br> X：[0 ~ 23] - 将保留给现场总线等扩展。 <br> X：[24 ~ 47] - 可以被外部的RTSI客户端使用。 |
| output_double_registerX(0-47) | DOUBLE | 浮点输出寄存器。<br> X：[0 ~ 23] - 将保留给现场总线等扩展。 <br> X：[24 ~ 47] - 可以被外部的RTSI客户端使用。 |
| input_bit_registerX(64-127) | BOOL | 布尔输入寄存器。<br> X：[0 ~ 63] - 将保留给现场总线等扩展。 <br> X：[64 ~ 127] - 可以被外部的RTSI客户端使用。 |
| input_int_registerX(0-47) | INT32 | 整型输入寄存器。<br> X：[0 ~ 23] - 将保留给现场总线等扩展。 <br> X：[24 ~ 47] - 可以被外部的RTSI客户端使用。 |
| input_double_registerX(0-47) | DOUBLE | 浮点输入寄存器。<br> X：[0 ~ 23] - 将保留给现场总线等扩展。 <br> X：[24 ~ 47] - 可以被外部的RTSI客户端使用。 |

> *1: 该变量设置的是一个百分比，模拟输出值 = (max - min) * 等级 + min。例如：等级设置为0.5，电流模式，则输出的电流 = (0.02 - 0.004) * 0.5 + 0.004
> *1: 电压范围：0-10v。电流范围：0.004-0.02A

## 3.变量类型  

| 类型名称 | 占据字节数 |
| :---: | :---: |
| BOOL | 1 |
| UINT8 | 1 |
| UINT16 | 2 |
| UINT32 | 4 |
| INT32 | 4 |
| DOUBLE | 8 |
| VECTOR3D | 24 |
| VECTOR6INT32 | 24 |
| VECTOR6D | 48 |

# 四、协议详解
一个数据包我们称之为一封报文，每封报文的结构如下：  
| 名称 | 类型 |
| :---: | :---: |
| 报文头 | <报文头> |
| 报文内容 | <内容> |

- 注意：数据采用大端模式

## 1.报文头  

| 名称 | 类型 |
| :---: | :---: |
| 报文长度 | uint16_t |
| 报文类型 | uint8_t |


## 2.报文类型  

| 报文类型 | 十进制的值 | 对应的ASCII码 |
| :---: | :---: | :---: |
| RTSI_REQUEST_PROTOCOL_VERSION | 86 | V |
| RTSI_GET_ELITECONTROL_VERSION | 118 | v |
| RTSI_TEXT_MESSAGE | 77 | M |
| RTSI_DATA_PACKAGE | 85 | U |
| RTSI_CONTROL_PACKAGE_SETUP_OUTPUTS | 79 | O |
| RTSI_CONTROL_PACKAGE_SETUP_INPUTS | 73 | I |
| RTSI_CONTROL_PACKAGE_START | 83 | S |
| RTSI_CONTROL_PACKAGE_PAUSE | 80 | P |

## 3.报文  
说明：
EE:外部可执行程序
CON:控制器

### (1).RTSI_REQUEST_PROTOCOL_VERSION  

- 报文：  

    | 名称 | 类型 |
    | :---: | :---: |
    | 报文头 | 如前 |
    | 协议版本 | uint16_t |

- 说明：校验协议版本。数据方向：EE->CON

- CON回复报文：  

    | 名称 | 类型 |
    | :---: | :---: |
    | 报文头 | 如前 |
    | 校验是否成功 | uint8_t |

- 说明：控制器根据接收到的协议版本进行校验，并返回校验是否成功的结果。0代表失败，1代表成功。数据方向：CON->EE

### (2).RTSI_GET_ELITECONTROL_VERSION  

- 报文：

    | 名称 | 类型 |
    | :---: | :---: |
    | 报文头 | 如前 |

- 说明：请求控制器的主版本、次版本、bug-fix版本、编译版本。数据方向：EE->CON

- CON回复报文：

    | 名称 | 类型 |
    | :---: | :---: |
    | 报文头 | 如前 |
    | 主版本 | uint32_t |
    | 次版本 | uint32_t |
    | bug-fix | uint32_t |
    | 编译版本 | uint32_t |

-说明：版本信息以网络字节发送。数据方向：CON->EE

### (3).RTSI_TEXT_MESSAGE

- 报文  

    | 名称 | 类型 |
    | :---: | :---: |
    | 报文头 | 如前 |
    | 消息长度 | uint8_t |
    | 消息 | string |
    | 源长度 | uint8_t |
    | 源 | string |
    | level | uint8_t |

- 说明：控制器和外部程序互相发送消息的报文，消息会显示在log窗口内。其中“源”代表的是“消息源”。控制器的消息源是 EliteRTSI 。数据方向：EE->CON、CON->EE

### (4).RTSI_DATA_PACKAGE

- 报文

    | 名称 | 类型 |
    | :---: | :---: |
    | 报文头 | 如前 |
    | 订阅ID | uint8_t |
    | < 值 > | < bytes > |

- 说明：控制器/外部程序发送给对方的数据包，用于发送/设置订阅的数据。数据方向：EE->CON、CON->EE

### (5).RTSI_CONTROL_PACKAGE_SETUP_OUTPUTS

- 报文：

    | 名称 | 类型 |
    | :---: | :---: |
    | 报文头 | 如前 |
    | 输出频率 | double |
    | 订阅变量名 | string |

- 说明：目前控制器支持自定义订阅变量名，自定义输出频率。订阅变量名的格式为：payload,payload_cog... 使用“,”分割。当已经有订阅，再次发送订阅时，会覆盖之前的订阅。数据方向：EE->CON。

- CON回复报文：  

    | 名称 | 类型 |
    | :---: | :---: |
    | 报文头 | 如前 |
    | 订阅ID | uint8_t |
    | 订阅变量类型 | string |

- 说明：按订阅的顺序回复变量名对应的类型，格式为：DOUBLE,VECTOR3D... 使用“,”分割。如果未找到将会返回"NOT_FOUND"，且在之后使用RTSI_DATA_PACKAGE包所发送的数据中将略过该项。数据方向：CON->EE

### (6).RTSI_CONTROL_PACKAGE_SETUP_INPUTS

- 报文：

    | 名称 | 类型 |
    | :---: | :---: |
    | 报文头 | 如前 |
    | 订阅变量名 | string |

- 说明：目前控制器支持自定义订阅变量名。订阅变量名的格式为：speed_slider_mask,speed_slider_fraction... 使用“,”分割。当已经有订阅，再次发送订阅时，会覆盖之前的订阅。数据方向：EE->CON。

- CON回复报文：  

    | 名称 | 类型 |
    | :---: | :---: |
    | 报文头 | 如前 |
    | 订阅ID | uint8_t |
    | 订阅变量类型 | string |

- 说明：按订阅的顺序回复变量名对应的类型，格式为：UINT32,DOUBLE... 使用“,”分割。如果未找到将会返回"NOT_FOUND"，如果已被订阅将会返回"IN_USE"，且在之后使用RTSI_DATA_PACKAGE包所发送的数据中将略过该项。数据方向：CON->EE

### (7).RTSI_CONTROL_PACKAGE_START

- 报文：

    | 名称 | 类型 |
    | :---: | :---: |
    | 报文头 | 如前 |

- 说明：当订阅结束后，发送开始信号以开始“同步循环”

- CON回复报文：  

    | 名称 | 类型 |
    | :---: | :---: |
    | 报文头 | 如前 |
    | 是否开始 | uint8_t |

- 说明：控制器接到开始信号后将检查是否可以开始“同步循环”，如果可以“是否开始”为1否则为0

### (8).RTSI_CONTROL_PACKAGE_PAUSE

- 报文：

    | 名称 | 类型 |
    | :---: | :---: |
    | 报文头 | 如前 |

- 说明：暂停“同步循环”

- CON回复报文：  

    | 名称 | 类型 |
    | :---: | :---: |
    | 报文头 | 如前 |
    | 是否暂停 | uint8_t |

- 说明：控制器接到暂停信号后将暂停“循环同步”，“是否暂停” 始终为1。
