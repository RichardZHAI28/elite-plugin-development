package cn.elibot.plugin.samples.component.panel;

import cn.elibot.plugin.samples.component.resource.ResourceSupport;
import cn.elibot.robot.commons.lang.StringUtils;
import cn.elibot.robot.plugin.ui.SwingService;
import cn.elibot.robot.plugin.ui.model.BaseKeyboardCallback;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class KeyboardPanel extends JPanel {
    public KeyboardPanel() {
        this.setLayout(new BorderLayout());
        JPanel panel = new JPanel(null);

        JLabel l1 = new JLabel(Common.change(ResourceSupport.tr("keyboard_letter")));
        l1.setBounds(200, 50, 200, 35);
        JTextField tx1 = new JTextField();
        tx1.setColumns(30);
        tx1.setBounds(400, 50, 200, 35);
        tx1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                SwingService.keyboardService.showLetterKeyboard(tx1, null, false, new BaseKeyboardCallback() {
                    @Override
                    public void onOk(Object o) {
                        System.out.println(o.toString());
                    }
                });
            }
        });

        JLabel l2 = new JLabel(Common.change(ResourceSupport.tr("keyboard_password")));
        l2.setBounds(200, 95, 200, 35);
        JPasswordField tx2 = new JPasswordField();
        tx2.setColumns(30);
        tx2.setBounds(400, 95, 200, 35);
        tx2.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                SwingService.keyboardService.showLetterKeyboard(tx2, null, true, new BaseKeyboardCallback() {
                    @Override
                    public void onOk(Object o) {
                        System.out.println(o.toString());
                    }
                });
            }
        });

        JLabel l3 = new JLabel(Common.change(ResourceSupport.tr("keyboard_number")));
        l3.setBounds(200, 140, 200, 35);
        JTextField tx3 = new JTextField();
        tx3.setColumns(30);
        tx3.setBounds(400, 140, 200, 35);
        tx3.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                SwingService.keyboardService.showNumberKeyboard(tx3, StringUtils.isNullOrEmpty(tx3.getText()) ? null : Integer.parseInt(tx3.getText()), false, new BaseKeyboardCallback() {
                    @Override
                    public void onOk(Object o) {
                        tx3.setText(o.toString());
                        System.out.println(o);
                    }
                });
            }
        });

        JLabel l4 = new JLabel(Common.change(ResourceSupport.tr("keyboard_number_range")));
        l4.setBounds(200, 185, 200, 35);
        JTextField tx4 = new JTextField();
        tx4.setColumns(30);
        tx4.setBounds(400, 185, 200, 35);
        tx4.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                SwingService.keyboardService.showNumberKeyboard(tx4, StringUtils.isNullOrEmpty(tx4.getText()) ? null : Double.parseDouble(tx4.getText()), 100.0, 300.0, 3, new BaseKeyboardCallback() {
                    @Override
                    public void onOk(Object o) {
                        tx4.setText(o.toString());
                        System.out.println(o);
                    }
                });
            }
        });

        JLabel l5 = new JLabel(Common.change(ResourceSupport.tr("keyboard_ip_1")));
        l5.setBounds(200, 230, 200, 35);
        JTextField tx5 = new JTextField("0.0.0.0");
        tx5.setColumns(30);
        tx5.setBounds(400, 230, 200, 35);
        tx5.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                SwingService.keyboardService.showIpKeyboard(tx5, new BaseKeyboardCallback() {
                    @Override
                    public void onOk(Object o) {
                        System.out.println(o.toString());
                    }
                });
            }
        });

        JLabel l6 = new JLabel(Common.change(ResourceSupport.tr("keyboard_ip_2")));
        l6.setBounds(200, 275, 200, 35);
        JPanel tx6 = SwingService.ipPaneService.createIpPane(200, 35);
        tx6.setBounds(400, 275, 200, 35);


        panel.add(l1);
        panel.add(tx1);
        panel.add(l2);
        panel.add(tx2);
        panel.add(l3);
        panel.add(tx3);
        panel.add(l4);
        panel.add(tx4);
        panel.add(l5);
        panel.add(tx5);
        panel.add(l6);
        panel.add(tx6);

        this.add(panel);
    }
}
