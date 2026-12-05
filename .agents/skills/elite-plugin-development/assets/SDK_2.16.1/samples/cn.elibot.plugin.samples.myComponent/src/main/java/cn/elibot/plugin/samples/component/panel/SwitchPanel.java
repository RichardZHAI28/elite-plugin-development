package cn.elibot.plugin.samples.component.panel;

import cn.elibot.plugin.samples.component.resource.ResourceSupport;
import cn.elibot.robot.plugin.ui.SwingService;

import javax.swing.*;
import java.awt.*;
import java.util.ResourceBundle;

public class SwitchPanel extends JPanel {
    public SwitchPanel() {
        JPanel panel = new JPanel(new GridBagLayout());

        String str = Common.change(ResourceSupport.tr("switch_status")) + "： ";

        JLabel l2 = new JLabel(Common.change(ResourceSupport.tr("switch_set_size")));
        JPanel s2 = SwingService.switchButtonService.createSwitchButton(new Dimension(60, 30));
        JLabel l21 = new JLabel(str + ResourceSupport.tr("switch_off"));
        SwingService.switchButtonService.setStateListener(s2, selected -> {
            if (selected) {
                l21.setText(str + Common.change(ResourceSupport.tr("switch_on")));
            } else {
                l21.setText(str + Common.change(ResourceSupport.tr("switch_off")));
            }
        });

        Common.addComponent(panel, l2, 0, 1, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, s2, 1, 1, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l21, 2, 1, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);

        this.add(panel);
    }
}
