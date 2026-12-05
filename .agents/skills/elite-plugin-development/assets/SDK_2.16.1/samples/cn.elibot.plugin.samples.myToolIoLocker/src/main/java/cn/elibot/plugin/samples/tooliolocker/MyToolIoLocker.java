package cn.elibot.plugin.samples.tooliolocker;

import cn.elibot.plugin.samples.tooliolocker.resource.ResourceSupport;
import cn.elibot.robot.plugin.domain.system.toolio.ToolIoInterfaceLocker;
import cn.elibot.robot.plugin.domain.system.toolio.ToolIoInterfaceLockerEvent;
import cn.elibot.robot.plugin.domain.system.toolio.ToolIoLockerInterface;
import cn.elibot.robot.plugin.domain.system.toolio.domain.*;

public class MyToolIoLocker implements ToolIoLockerInterface {
    private static final ToolVoltage REQUIRED_VOLTAGE = ToolVoltage.TOOL_VOLTAGE_12V;
    private static final ToolVoltage SHUTDOWN_VOLTAGE = ToolVoltage.TOOL_VOLTAGE_0V;

    private static final BaudRate REQUIRED_BAUDRATE = BaudRate.BAUD_2400;
    private static final BaudRate SHUTDOWN_BAUDRATE = BaudRate.BAUD_115200;

    private static final Parity REQUIRED_PARITY = Parity.EVEN;
    private static final Parity SHUTDOWN_PARITY = Parity.NONE;

    private static final StopBits REQUIRED_STOPBITS = StopBits.TWO;
    private static final StopBits SHUTDOWN_STOPBITS = StopBits.ONE;

    private static final Boolean REQUIRED_MODBUS_RTU = Boolean.TRUE;
    private static final Boolean SHUTDOWN_MODBUS_RTU = Boolean.FALSE;

    private static final SerialUsageMode REQUIRED_USAGE_MODE = SerialUsageMode.DAEMON;
    private static final SerialUsageMode SHUTDOWN_USAGE_MODE = SerialUsageMode.SCRIPT;
    private static final AnalogDomain REQUIRED_TOOL_ANALOG_INPUT_DOMAIN = AnalogDomain.VOLTAGE;
    private static final AnalogDomain SHUTDOWN_TOOL_ANALOG_INPUT_DOMAIN = AnalogDomain.CURRENT;

    private static final AnalogDomain REQUIRED_TOOL_ANALOG_OUTPUT_DOMAIN = AnalogDomain.VOLTAGE;
    private static final AnalogDomain SHUTDOWN_TOOL_ANALOG_OUTPUT_DOMAIN = AnalogDomain.CURRENT;

    private static final ToolAnalogIoWorkMode REQUIRED_TOOL_ANALOG_IO_WORKMODE = ToolAnalogIoWorkMode.USART_MODE;
    private static final ToolAnalogIoWorkMode SHUTDOWN_TOOL_ANALOG_IO_WORKMODE = ToolAnalogIoWorkMode.ANALOG_IN_AND_OUT;

    private static final ToolDigitalIoWorkMode REQUIRED_TOOL_DIGITAL_IO_WORKMODE = ToolDigitalIoWorkMode.DUAL_PIN_MODE_1;
    private static final ToolDigitalIoWorkMode SHUTDOWN_TOOL_DIGITAL_IO_WORKMODE = ToolDigitalIoWorkMode.SINGLE_PIN_MODE;

    private static final ToolDigitalIo[] REQUIRED_TOOL_DIGITAL_IO = new ToolDigitalIo[4];
    private static final ToolDigitalIo[] SHUTDOWN_TOOL_DIGITAL_IO = new ToolDigitalIo[4];

    private ToolIoInterfaceLocker controllableInstance;


    @Override
    public void onLockGranted(ToolIoInterfaceLockerEvent toolIoInterfaceLockerEvent) {
        controllableInstance = toolIoInterfaceLockerEvent.getInterfaceLockerResource();
        controllableInstance.setToolVoltage(REQUIRED_VOLTAGE);
        ToolCommConfig toolCommConfig = new ToolCommConfig(true, REQUIRED_BAUDRATE, REQUIRED_PARITY, REQUIRED_STOPBITS, REQUIRED_MODBUS_RTU, REQUIRED_USAGE_MODE);
        controllableInstance.setToolCommConfig(toolCommConfig);
        controllableInstance.setToolAnalogInputDomain(REQUIRED_TOOL_ANALOG_INPUT_DOMAIN);
        controllableInstance.setToolAnalogOutputDomain(REQUIRED_TOOL_ANALOG_OUTPUT_DOMAIN);
        controllableInstance.setToolAnalogIoWorkMode(SHUTDOWN_TOOL_ANALOG_IO_WORKMODE);
        controllableInstance.setToolDigitalIoWorkMode(REQUIRED_TOOL_DIGITAL_IO_WORKMODE);
        for (int i = 0; i < REQUIRED_TOOL_DIGITAL_IO.length; i++) {
            REQUIRED_TOOL_DIGITAL_IO[i] = new ToolDigitalIo();
            controllableInstance.setToolDigitalIoConfig(i, REQUIRED_TOOL_DIGITAL_IO[i]);
        }
    }

    @Override
    public void onLockToBeRevoked(ToolIoInterfaceLockerEvent toolIoInterfaceLockerEvent) {
        controllableInstance = toolIoInterfaceLockerEvent.getInterfaceLockerResource();
        controllableInstance.hasLocked();
        controllableInstance.setToolVoltage(SHUTDOWN_VOLTAGE);
        ToolCommConfig toolCommConfig = new ToolCommConfig(false, SHUTDOWN_BAUDRATE, SHUTDOWN_PARITY, SHUTDOWN_STOPBITS, SHUTDOWN_MODBUS_RTU, SHUTDOWN_USAGE_MODE);
        controllableInstance.setToolCommConfig(toolCommConfig);
        controllableInstance.setToolAnalogInputDomain(SHUTDOWN_TOOL_ANALOG_INPUT_DOMAIN);
        controllableInstance.setToolAnalogOutputDomain(SHUTDOWN_TOOL_ANALOG_OUTPUT_DOMAIN);
        controllableInstance.setToolAnalogIoWorkMode(SHUTDOWN_TOOL_ANALOG_IO_WORKMODE);
        controllableInstance.setToolDigitalIoWorkMode(SHUTDOWN_TOOL_DIGITAL_IO_WORKMODE);
        for (int i = 0; i < SHUTDOWN_TOOL_DIGITAL_IO.length; i++) {
            SHUTDOWN_TOOL_DIGITAL_IO[i] = new ToolDigitalIo();
            controllableInstance.setToolDigitalIoConfig(i, SHUTDOWN_TOOL_DIGITAL_IO[i]);
        }
    }

    @Override
    public String getDisplayName() {
        return ResourceSupport.tr("exampleIoLocker");
    }

    public ToolVoltage getRequiredVoltage() {
        return REQUIRED_VOLTAGE;
    }

    public ToolVoltage getShutdownVoltage() {
        return SHUTDOWN_VOLTAGE;
    }

    public BaudRate getRequiredBaudrate() {
        return REQUIRED_BAUDRATE;
    }

    public BaudRate getShutdownBaudrate() {
        return SHUTDOWN_BAUDRATE;
    }

    public Parity getRequiredParity() {
        return REQUIRED_PARITY;
    }

    public Parity getShutdownParity() {
        return SHUTDOWN_PARITY;
    }

    public StopBits getRequiredStopbits() {
        return REQUIRED_STOPBITS;
    }

    public StopBits getShutdownStopbits() {
        return SHUTDOWN_STOPBITS;
    }

    public AnalogDomain getRequiredToolAnalogInputDomain() {
        return REQUIRED_TOOL_ANALOG_INPUT_DOMAIN;
    }

    public AnalogDomain getShutdownToolAnalogInputDomain() {
        return SHUTDOWN_TOOL_ANALOG_INPUT_DOMAIN;
    }

    public AnalogDomain getRequiredToolAnalogOutputDomain() {
        return REQUIRED_TOOL_ANALOG_OUTPUT_DOMAIN;
    }

    public AnalogDomain getShutdownToolAnalogOutputDomain() {
        return SHUTDOWN_TOOL_ANALOG_OUTPUT_DOMAIN;
    }

    public ToolAnalogIoWorkMode getRequiredToolAnalogIoWorkmode() {
        return REQUIRED_TOOL_ANALOG_IO_WORKMODE;
    }

    public ToolAnalogIoWorkMode getShutdownToolAnalogIoWorkmode() {
        return SHUTDOWN_TOOL_ANALOG_IO_WORKMODE;
    }

    public ToolDigitalIoWorkMode getRequiredToolDigitalIoWorkmode() {
        return REQUIRED_TOOL_DIGITAL_IO_WORKMODE;
    }

    public ToolDigitalIoWorkMode getShutdownToolDigitalIoWorkmode() {
        return SHUTDOWN_TOOL_DIGITAL_IO_WORKMODE;
    }

    public ToolDigitalIo[] getRequiredToolDigitalIo() {
        return REQUIRED_TOOL_DIGITAL_IO;
    }

    public ToolDigitalIo[] getShutdownToolDigitalIo() {
        return SHUTDOWN_TOOL_DIGITAL_IO;
    }
}
