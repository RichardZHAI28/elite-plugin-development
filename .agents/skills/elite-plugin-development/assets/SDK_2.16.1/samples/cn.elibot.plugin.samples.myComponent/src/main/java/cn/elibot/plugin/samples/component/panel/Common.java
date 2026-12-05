package cn.elibot.plugin.samples.component.panel;

import javax.swing.*;
import java.awt.*;

public class Common {
    public static void addComponent(JPanel panel, Component c, int x, int y, int width, int height, int ipadx,
                                    int ipady, double weightx, double weighty, int fill, int anchor) {
        int dx = 0;
        byte dy;
        if (c instanceof JSeparator) {
            dy = 4;
        } else {
            dx = 4;
            dy = 2;
        }

        addComponent(panel, c, x, y, width, height, ipadx, ipady, dx, dy, weightx, weighty, fill, anchor);
    }

    public static void addComponent(JPanel panel, Component c, int x, int y, int width, int height, int ipadx,
                                    int ipady, int dx, int dy, double weightx, double weighty, int fill, int anchor) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = width;
        gbc.gridheight = height;
        gbc.ipadx = c instanceof JComboBox ? Math.max(4, ipadx) : ipadx;
        gbc.ipady = c instanceof JTextField ? Math.max(6, ipady) : ipady;
        gbc.insets = new Insets(dy, dx, dy, dx);
        gbc.weightx = weightx;
        gbc.weighty = weighty;
        gbc.fill = fill;
        gbc.anchor = anchor;
        panel.add(c, gbc);
    }

    public static String change(String str) {
        /*try {
            return new String(str.getBytes("ISO-8859-1"), "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
        }*/
        return str;
    }
}
