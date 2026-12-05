package cn.elibot.plugin.samples.tooliolocker;

import cn.elibot.plugin.samples.tooliolocker.resource.ResourceSupport;
import cn.elibot.robot.commons.lang.swing.FontUtils;
import cn.elibot.robot.plugin.contribution.configuration.SwingConfigurationNodeView;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MyToolIOLockerNodeView implements SwingConfigurationNodeView<MyToolIOLockerContribution> {
    private GridBagConstraintsFactory gridBagFactory;
    private MyToolIoLocker myToolIoLocker;
    private JPanel parameterPanel;

    public MyToolIOLockerNodeView() {
    }

    @Override
    public void buildUI(JPanel jPanel, final MyToolIOLockerContribution functionContribution) {
        gridBagFactory = new GridBagConstraintsFactory();
        parameterPanel = new JPanel();
        parameterPanel.setLayout(new GridBagLayout());
        parameterPanel.setBorder(new EmptyBorder(5, 20, 5, 20));
        myToolIoLocker = functionContribution.getToolIOLocker();
        addComponentsIntoPanel();
        parameterPanel.add(Box.createGlue(), gridBagFactory.createExpanding(0, 9, 6, 1));
        jPanel.add(parameterPanel);

    }


    private void addComponentsIntoPanel() {
        addTableHeader();
        addClassification();
        initControlTextFields();
        initNoControlTextFields();
    }

    private void addTableHeader() {
        createHeaderOfDataPanel(ResourceSupport.tr("ioName"), JLabel.LEFT, 0);
        createHeaderOfDataPanel(ResourceSupport.tr("haveControl"), JLabel.CENTER, 2);
        createHeaderOfDataPanel(ResourceSupport.tr("noControl"), JLabel.CENTER, 4);
    }

    private void createHeaderOfDataPanel(String headerName, int horizontalAlignment, int xPos) {
        JLabel headerLabel = new JLabel();
        headerLabel.setHorizontalAlignment(horizontalAlignment);
        headerLabel.setText(headerName);
        headerLabel.setFont(FontUtils.SIZE_18_FONT_BOLD);
        headerLabel.setPreferredSize(new Dimension(180, 30));
        parameterPanel.add(headerLabel, gridBagFactory.createExpandingHorizontal(xPos, 0, 1, 1));
    }

    private void addClassification() {
        createClassificationOfDataPanel(ResourceSupport.tr("ioWorkMode"), 1);
        createClassificationOfDataPanel(ResourceSupport.tr("baudRate"), 2);
        createClassificationOfDataPanel(ResourceSupport.tr("parity"), 3);
        createClassificationOfDataPanel(ResourceSupport.tr("stopBits"), 4);
        createClassificationOfDataPanel(ResourceSupport.tr("modbusRTUMode"), 5);
        createClassificationOfDataPanel(ResourceSupport.tr("serialUsage"), 6);
        createClassificationOfDataPanel("analog_in[2]", 7);
        createClassificationOfDataPanel("analog_out[2]", 8);
        createClassificationOfDataPanel(ResourceSupport.tr("toolOutputVoltage"), 9);
        createClassificationOfDataPanel(ResourceSupport.tr("ioWorkMode"), 10);
    }

    private void createClassificationOfDataPanel(String labelText, int yPos) {
        JLabel classificationLabel = new JLabel();
        classificationLabel.setHorizontalAlignment(JLabel.LEFT);
        classificationLabel.setText(labelText);
        parameterPanel.add(classificationLabel, gridBagFactory.createExpandingHorizontal(0, yPos, 2, 1));
    }

    private void initControlTextFields() {
        JFormattedTextField textFieldControlIoWorkMode = new JFormattedTextField();
        initTextField(textFieldControlIoWorkMode, myToolIoLocker.getRequiredToolAnalogIoWorkmode().name(), 2, 1);
        JFormattedTextField textFieldControlBaudRate = new JFormattedTextField();
        initTextField(textFieldControlBaudRate, myToolIoLocker.getRequiredBaudrate().name(), 2, 2);
        JFormattedTextField textFieldControlParity = new JFormattedTextField();
        initTextField(textFieldControlParity, myToolIoLocker.getRequiredParity().name(), 2, 3);
        JFormattedTextField textFieldControlStopBits = new JFormattedTextField();
        initTextField(textFieldControlStopBits, myToolIoLocker.getRequiredStopbits().name(), 2, 4);
        JFormattedTextField textFieldControlModbusRtuMode = new JFormattedTextField();
        initTextField(textFieldControlModbusRtuMode, "True", 2, 5);
        JFormattedTextField textFieldControlUsageMode = new JFormattedTextField();
        initTextField(textFieldControlUsageMode, "Daemon", 2, 6);
        JFormattedTextField textFieldControlAnalogIn = new JFormattedTextField();
        initTextField(textFieldControlAnalogIn, myToolIoLocker.getRequiredToolAnalogInputDomain().name(), 2, 7);
        JFormattedTextField textFieldControlAnalogOut = new JFormattedTextField();
        initTextField(textFieldControlAnalogOut, myToolIoLocker.getRequiredToolAnalogOutputDomain().name(), 2, 8);
        JFormattedTextField textFieldControlToolOutputVoltage = new JFormattedTextField();
        initTextField(textFieldControlToolOutputVoltage, myToolIoLocker.getRequiredVoltage().name(), 2, 9);
        JFormattedTextField textFieldControlWorkMode = new JFormattedTextField();
        initTextField(textFieldControlWorkMode, myToolIoLocker.getRequiredToolDigitalIoWorkmode().name(), 2, 10);
    }

    private void initNoControlTextFields() {
        JFormattedTextField textFieldNoControlIoWorkMode = new JFormattedTextField();
        initTextField(textFieldNoControlIoWorkMode, myToolIoLocker.getShutdownToolAnalogIoWorkmode().name(), 4, 1);
        JFormattedTextField textFieldNoControlBaudRate = new JFormattedTextField();
        initTextField(textFieldNoControlBaudRate, myToolIoLocker.getShutdownBaudrate().name(), 4, 2);
        JFormattedTextField textFieldNoControlParity = new JFormattedTextField();
        initTextField(textFieldNoControlParity, myToolIoLocker.getShutdownParity().name(), 4, 3);
        JFormattedTextField textFieldNoControlStopBits = new JFormattedTextField();
        initTextField(textFieldNoControlStopBits, myToolIoLocker.getShutdownStopbits().name(), 4, 4);
        JFormattedTextField textFieldControlModbusRtuMode = new JFormattedTextField();
        initTextField(textFieldControlModbusRtuMode, "False", 4, 5);
        JFormattedTextField textFieldControlUsageMode = new JFormattedTextField();
        initTextField(textFieldControlUsageMode, "Script", 4, 6);
        JFormattedTextField textFieldNoControlAnalogIn = new JFormattedTextField();
        initTextField(textFieldNoControlAnalogIn, myToolIoLocker.getShutdownToolAnalogInputDomain().name(), 4, 7);
        JFormattedTextField textFieldNoControlAnalogOut = new JFormattedTextField();
        initTextField(textFieldNoControlAnalogOut, myToolIoLocker.getShutdownToolAnalogOutputDomain().name(), 4, 8);
        JFormattedTextField textFieldNoControlToolOutputVoltage = new JFormattedTextField();
        initTextField(textFieldNoControlToolOutputVoltage, myToolIoLocker.getShutdownVoltage().name(), 4, 9);
        JFormattedTextField textFieldNoControlWorkMode = new JFormattedTextField();
        initTextField(textFieldNoControlWorkMode, myToolIoLocker.getShutdownToolDigitalIoWorkmode().name(), 4, 10);
    }

    private void initTextField(JTextField textField, String value, int xPos, int yPos) {
        if (textField == null) {
            return;
        }
        textField.setColumns(JTextField.SOUTH_WEST);
        textField.setHorizontalAlignment(JTextField.RIGHT);
        textField.setText(value);
        textField.setMinimumSize(new Dimension(100, 32));
        textField.setPreferredSize(new Dimension(100, 32));
        textField.setEditable(false);
        textField.setEnabled(false);
        parameterPanel.add(textField, gridBagFactory.createExpandingHorizontal(xPos, yPos, 1, 1));
    }

    @Override
    public void contributionViewDestruction() {

    }
}
