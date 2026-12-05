package cn.elibot.plugin.samples.component.panel;

import cn.elibot.plugin.samples.component.resource.ResourceSupport;
import cn.elibot.robot.plugin.ui.SwingService;
import cn.elibot.robot.plugin.ui.model.BaseKeyboardCallback;
import cn.elibot.robot.plugin.ui.model.TipLocation;
import cn.elibot.robot.plugin.ui.model.TipType;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ResourceBundle;
import java.util.regex.Pattern;

public class TipPanel extends JPanel {
    public TipPanel() {
        JPanel panel = new JPanel(new GridBagLayout());

        JButton b1 = new JButton(Common.change(ResourceSupport.tr("tip_normal")));
        b1.addActionListener(e -> {
            SwingService.tipService.showTip(b1, Common.change(ResourceSupport.tr("tip_normal")), TipType.INFO);
        });
        JButton b2 = new JButton(Common.change(ResourceSupport.tr("tip_warning")));
        b2.addActionListener(e -> {
            SwingService.tipService.showTip(b2, Common.change(ResourceSupport.tr("tip_warning")), TipType.WARNING);
        });
        JButton b3 = new JButton(Common.change(ResourceSupport.tr("tip_success")));
        b3.addActionListener(e -> {
            SwingService.tipService.showTip(b3, Common.change(ResourceSupport.tr("tip_success")), TipType.SUCCESS);
        });
        JButton b4 = new JButton(Common.change(ResourceSupport.tr("tip_error")));
        b4.addActionListener(e -> {
            SwingService.tipService.showTip(b4, Common.change(ResourceSupport.tr("tip_error")), TipType.ERROR);
        });
        JButton b5 = new JButton(Common.change(ResourceSupport.tr("tip_top_left")));
        b5.addActionListener(e -> {
            SwingService.tipService.showTip(b5, Common.change(ResourceSupport.tr("tip_error")), TipLocation.TOP_LEFT);
        });
        JButton b6 = new JButton(Common.change(ResourceSupport.tr("tip_top")));
        b6.addActionListener(e -> {
            SwingService.tipService.showTip(b6, Common.change(ResourceSupport.tr("tip_error")), TipLocation.TOP);
        });
        JButton b7 = new JButton(Common.change(ResourceSupport.tr("tip_top_right")));
        b7.addActionListener(e -> {
            SwingService.tipService.showTip(b7, Common.change(ResourceSupport.tr("tip_error")), TipLocation.TOP_RIGHT);
        });
        JButton b8 = new JButton(Common.change(ResourceSupport.tr("tip_right_top")));
        b8.addActionListener(e -> {
            SwingService.tipService.showTip(b8, Common.change(ResourceSupport.tr("tip_error")), TipLocation.RIGHT_TOP);
        });
        JButton b9 = new JButton(Common.change(ResourceSupport.tr("tip_right")));
        b9.addActionListener(e -> {
            SwingService.tipService.showTip(b9, Common.change(ResourceSupport.tr("tip_error")), TipLocation.RIGHT);
        });
        JButton b10 = new JButton(Common.change(ResourceSupport.tr("tip_right_bottom")));
        b10.addActionListener(e -> {
            SwingService.tipService.showTip(b10, Common.change(ResourceSupport.tr("tip_error")), TipLocation.RIGHT_BOTTOM);
        });
        JButton b11 = new JButton(Common.change(ResourceSupport.tr("tip_bottom_left")));
        b11.addActionListener(e -> {
            SwingService.tipService.showTip(b11, Common.change(ResourceSupport.tr("tip_error")), TipLocation.BOTTOM_LEFT);
        });
        JButton b12 = new JButton(Common.change(ResourceSupport.tr("tip_bottom")));
        b12.addActionListener(e -> {
            SwingService.tipService.showTip(b12, Common.change(ResourceSupport.tr("tip_error")), TipLocation.BOTTOM);
        });
        JButton b13 = new JButton(Common.change(ResourceSupport.tr("tip_bottom_right")));
        b13.addActionListener(e -> {
            SwingService.tipService.showTip(b13, Common.change(ResourceSupport.tr("tip_error")), TipLocation.BOTTOM_RIGHT);
        });
        JButton b14 = new JButton(Common.change(ResourceSupport.tr("tip_left_top")));
        b14.addActionListener(e -> {
            SwingService.tipService.showTip(b14, Common.change(ResourceSupport.tr("tip_error")), TipLocation.LEFT_TOP);
        });
        JButton b15 = new JButton(Common.change(ResourceSupport.tr("tip_left")));
        b15.addActionListener(e -> {
            SwingService.tipService.showTip(b15, Common.change(ResourceSupport.tr("tip_error")), TipLocation.LEFT);
        });
        JButton b16 = new JButton(Common.change(ResourceSupport.tr("tip_left_bottom")));
        b16.addActionListener(e -> {
            SwingService.tipService.showTip(b16, Common.change(ResourceSupport.tr("tip_error")), TipLocation.LEFT_BOTTOM);
        });

        JLabel l1 = new JLabel(Common.change(ResourceSupport.tr("tip_tel_check")));
        JTextField t1 = new JTextField(30);
        String reg = "^[1](([3|5|8][\\d])|([4][4,5,6,7,8,9])|([6][2,5,6,7])|([7][^9])|([9][1,8,9]))[\\d]{8}$";
        t1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                SwingService.keyboardService.showLetterKeyboard(t1.getText(), null, new BaseKeyboardCallback() {
                    @Override
                    public void onOk(Object o) {
                        t1.setText(o.toString());
                        boolean flag = Pattern.compile(reg).matcher(o.toString()).matches();
                        if (!flag) {
                            SwingService.tipService.showTip(t1, Common.change(ResourceSupport.tr("tip_tel_message")));
                        }
                    }
                });
            }
        });

        JLabel l2 = new JLabel(Common.change(ResourceSupport.tr("tip_number_check")));
        JTextField t2 = new JTextField(30);
        String reg1 = "^[0-9]*$";
        t2.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                SwingService.keyboardService.showLetterKeyboard(t2, null, false, new BaseKeyboardCallback() {
                    @Override
                    public void onOk(Object o) {
                        boolean flag = Pattern.compile(reg1).matcher(o.toString()).matches();
                        if (!flag) {
                            SwingService.tipService.showTip(t2, Common.change(ResourceSupport.tr("tip_number_message")));
                        }
                    }
                });
            }
        });

        Common.addComponent(panel, l1, 0, 1, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, t1, 1, 1, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l2, 0, 2, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, t2, 1, 2, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);

        Common.addComponent(panel, b1, 0, 3, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b2, 0, 4, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b3, 0, 5, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b4, 0, 6, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b5, 0, 7, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b6, 0, 8, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b7, 0, 9, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b8, 0, 10, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b9, 0, 11, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b10, 0, 12, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b11, 0, 13, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b12, 0, 14, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b13, 0, 15, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b14, 0, 16, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b15, 0, 17, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, b16, 0, 18, 2, 1, 16, 0, 0.0D, 0.0D, 2, 10);

        this.add(panel);
    }
}
