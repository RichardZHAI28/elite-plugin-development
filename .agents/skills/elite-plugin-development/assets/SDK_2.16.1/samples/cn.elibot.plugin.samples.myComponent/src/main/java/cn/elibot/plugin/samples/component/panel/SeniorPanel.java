package cn.elibot.plugin.samples.component.panel;

import cn.elibot.plugin.samples.component.resource.ResourceSupport;
import cn.elibot.robot.plugin.ui.SwingService;

import javax.swing.*;

public class SeniorPanel extends JPanel {
    public SeniorPanel() {
        this.setLayout(null);
        JPanel s1 = SwingService.seniorPaneService.createSeniorPane();
        s1.setBounds(10, 60, 400, 250);
        s1.add(new JLabel(ResourceSupport.tr("default_panel")));
        this.add(s1);

        JPanel s2 = SwingService.seniorPaneService.createSeniorPane(30);
        s2.setBounds(420, 60, 400, 250);
        s2.add(new JLabel(ResourceSupport.tr("fillet_radius_panel")));
        this.add(s2);

        JPanel s3 = SwingService.seniorPaneService.createSeniorPane(ResourceSupport.tr("panel_title"));
        s3.setBounds(10, 320, 400, 250);
        s3.add(new JLabel(ResourceSupport.tr("title_panel")));
        this.add(s3);
    }
}
