package cn.elibot.plugin.samples.function;


import cn.elibot.plugin.samples.function.resource.ResourceSupport;
import cn.elibot.robot.plugin.contribution.configuration.ConfigurationViewAPIProvider;
import cn.elibot.robot.plugin.contribution.configuration.SwingConfigurationNodeView;

import javax.swing.*;
import java.awt.*;


public class MyFunctionNodeView implements SwingConfigurationNodeView<MyFunctionContribution> {
    private static final String SHOW_MUL_KEY = "function_mul";
    private static final String SHOW_ADD_KEY = "function_add";
    private JCheckBox mulCheckBox;
    private JCheckBox addCheckBox;

    public MyFunctionNodeView(ConfigurationViewAPIProvider configurationViewAPIProvider) {
    }

    @Override
    public void buildUI(JPanel jPanel, final MyFunctionContribution functionContribution) {
        jPanel.setLayout(new BoxLayout(jPanel, BoxLayout.Y_AXIS));
        jPanel.add(createInfo());
        jPanel.add(createVerticalSpacing());
        jPanel.add(createShowMulChecked(functionContribution));
        jPanel.add(createShowAddChecked(functionContribution));
        jPanel.add(Box.createVerticalGlue());
    }

    public void setMulChecked(boolean checked) {
        if (mulCheckBox.isSelected() != checked) {
            mulCheckBox.setSelected(checked);
        }
    }

    public void setAddChecked(boolean checked) {
        if (addCheckBox.isSelected() != checked) {
            addCheckBox.setSelected(checked);
        }
    }

    private Box createInfo() {
        Box infoBox = Box.createHorizontalBox();
        infoBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel label = new JLabel(ResourceSupport.tr("function_description"));
        infoBox.add(label);
        infoBox.add(Box.createHorizontalGlue());
        return infoBox;
    }

    private Box createShowMulChecked(MyFunctionContribution contribution) {
        Box showMulBox = Box.createHorizontalBox();
        showMulBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        mulCheckBox = new JCheckBox(ResourceSupport.tr("add") + " mul() " + ResourceSupport.tr("function"));
        mulCheckBox.setHorizontalTextPosition(SwingConstants.RIGHT);
        mulCheckBox.addItemListener(contribution.getListener(SHOW_MUL_KEY));
        showMulBox.add(mulCheckBox);
        return showMulBox;
    }

    private Box createShowAddChecked(MyFunctionContribution contribution) {
        Box showMulBox = Box.createHorizontalBox();
        showMulBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        addCheckBox = new JCheckBox(ResourceSupport.tr("add") + " add() " + ResourceSupport.tr("function"));
        // 设置文本相对于图标的水平位置。
        addCheckBox.setHorizontalTextPosition(SwingConstants.RIGHT);
        addCheckBox.addItemListener(contribution.getListener(SHOW_ADD_KEY));
        showMulBox.add(addCheckBox);
        return showMulBox;
    }

    private Component createVerticalSpacing() {
        return Box.createRigidArea(new Dimension(0, 10));
    }

    @Override
    public void contributionViewDestruction() {

    }
}
