package cn.elibot.plugin.samples.component.panel;

import cn.elibot.plugin.samples.component.resource.ImageHelper;
import cn.elibot.plugin.samples.component.resource.ResourceSupport;
import cn.elibot.robot.plugin.ui.SwingService;

import javax.swing.*;
import java.awt.*;

public class ButtonPanel extends JPanel {
    public ButtonPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        JLabel l1 = new JLabel(Common.change(ResourceSupport.tr("button_default")));
        JButton b1 = new JButton("Default");
        JButton b2 = new JButton("Default");
        b2.setIcon(ImageHelper.loadImage("find.png"));
        JButton b3 = new JButton();
        b3.setIcon(ImageHelper.loadImage("find.png"));
        JButton b4 = new JButton("Default");
        b4.setIcon(ImageHelper.loadImage("find.png"));
        b4.setEnabled(false);

        JLabel l2 = new JLabel(Common.change(ResourceSupport.tr("button_primary")));
        JButton b5 = new JButton("Primary");
        SwingService.buttonUiService.setPrimaryUi(b5);
        JButton b6 = new JButton("Primary");
        b6.setIcon(ImageHelper.loadImage("find_w.png"));
        SwingService.buttonUiService.setPrimaryUi(b6);
        JButton b7 = new JButton();
        b7.setIcon(ImageHelper.loadImage("find_w.png"));
        SwingService.buttonUiService.setPrimaryUi(b7);
        JButton b8 = new JButton("Primary");
        b8.setIcon(ImageHelper.loadImage("find_w.png"));
        SwingService.buttonUiService.setPrimaryUi(b8);
        b8.setEnabled(false);

        JLabel l3 = new JLabel(Common.change(ResourceSupport.tr("button_danger")));
        JButton b9 = new JButton("Danger");
        SwingService.buttonUiService.setDangerUi(b9);
        JButton b10 = new JButton("Danger");
        b10.setIcon(ImageHelper.loadImage("find_w.png"));
        SwingService.buttonUiService.setDangerUi(b10);
        JButton b11 = new JButton();
        b11.setIcon(ImageHelper.loadImage("find_w.png"));
        SwingService.buttonUiService.setDangerUi(b11);
        JButton b12 = new JButton("Danger");
        b12.setIcon(ImageHelper.loadImage("find_w.png"));
        SwingService.buttonUiService.setDangerUi(b12);
        b12.setEnabled(false);

        JLabel l4 = new JLabel(Common.change(ResourceSupport.tr("button_link")));
        JButton b13 = new JButton("Link");
        SwingService.buttonUiService.setLinkUi(b13);

        JLabel l5 = new JLabel(Common.change(ResourceSupport.tr("button_pre")));
        JButton b14 = new JButton("Home");
        SwingService.buttonUiService.setPreIconUi(b14, ImageHelper.loadImage("home.png"));
        JButton b15 = new JButton("Home");
        SwingService.buttonUiService.setPreIconUi(b15, ImageHelper.loadImage("home.png"));
        b15.setEnabled(false);

        Common.addComponent(panel, l1, 0, 0, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b1, 1, 0, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b2, 2, 0, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b3, 3, 0, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b4, 4, 0, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l2, 0, 1, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b5, 1, 1, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b6, 2, 1, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b7, 3, 1, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b8, 4, 1, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l3, 0, 2, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b9, 1, 2, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b10, 2, 2, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b11, 3, 2, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b12, 4, 2, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l4, 0, 3, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b13, 1, 3, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l5, 0, 4, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b14, 1, 4, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b15, 2, 4, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);

        this.add(panel);
    }
}
