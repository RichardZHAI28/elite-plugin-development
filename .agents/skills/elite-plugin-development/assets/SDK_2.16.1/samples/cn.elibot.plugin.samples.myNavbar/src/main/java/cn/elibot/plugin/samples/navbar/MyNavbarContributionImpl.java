package cn.elibot.plugin.samples.navbar;

import cn.elibot.plugin.samples.navbar.resource.ResourceSupport;
import cn.elibot.robot.commons.lang.swing.ThemeUtils;
import cn.elibot.robot.plugin.contribution.navbar.NavbarContribution;
import cn.elibot.robot.plugin.ui.SwingService;

import javax.swing.*;
import java.awt.*;

public class MyNavbarContributionImpl implements NavbarContribution {
    public MyNavbarContributionImpl() {
    }

    @Override
    public void buildUI(final JPanel panel) {
        panel.setLayout(new BorderLayout(5, 5));

        JPanel mainPanel = SwingService.seniorPaneService.createSeniorPane(ResourceSupport.tr("hello_world"));
        mainPanel.setLayout(new BorderLayout());
        panel.add(mainPanel, BorderLayout.CENTER);

        JLabel elitePluginLabel = new JLabel(ResourceSupport.tr("hello_elite_plugin"));
        elitePluginLabel.setHorizontalAlignment(SwingConstants.CENTER);
        Dimension labelSize = new Dimension(280, 36);
        elitePluginLabel.setPreferredSize(labelSize);
        elitePluginLabel.setMaximumSize(labelSize);
        elitePluginLabel.setMinimumSize(labelSize);
        mainPanel.add(elitePluginLabel, BorderLayout.CENTER);
    }

    @Override
    public void openView() {
        System.out.println("Hello World Navigator Contribution View Opened.");
    }

    @Override
    public void closeView() {
        System.out.println("Hello World Navigator Contribution View Closed.");
    }

    @Override
    public ViewDisplayMode getViewDisplayType() {
        return ViewDisplayMode.FLOATING_WINDOW;
    }

    @Override
    public Color getCustomTitleBackground() {
        return ThemeUtils.MAIN_MENU_COLOR;
    }
}
