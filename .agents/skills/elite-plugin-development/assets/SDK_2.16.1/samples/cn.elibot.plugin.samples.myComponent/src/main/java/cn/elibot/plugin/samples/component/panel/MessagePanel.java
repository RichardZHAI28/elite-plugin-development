package cn.elibot.plugin.samples.component.panel;

import cn.elibot.plugin.samples.component.resource.ResourceSupport;
import cn.elibot.robot.plugin.ui.SwingService;
import cn.elibot.robot.plugin.ui.model.MessageType;

import javax.swing.*;
import java.awt.*;
import java.util.ResourceBundle;

public class MessagePanel extends JPanel {
    public MessagePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        JButton btn0 = new JButton(Common.change(ResourceSupport.tr("message_info")));
        btn0.addActionListener(e -> {
            SwingService.messageService.showMessage(Common.change(ResourceSupport.tr("message_title")),
                    Common.change(ResourceSupport.tr("message-content")), MessageType.INFO);
        });

        JButton btn1 = new JButton(Common.change(ResourceSupport.tr("message_success")));
        btn1.addActionListener(e -> {
            SwingService.messageService.showMessage(Common.change(ResourceSupport.tr("message_title")),
                    Common.change(ResourceSupport.tr("message-content")), MessageType.SUCCESS);
        });

        JButton btn2 = new JButton(Common.change(ResourceSupport.tr("message_error")));
        btn2.addActionListener(e -> {
            SwingService.messageService.showMessage(Common.change(ResourceSupport.tr("message_title")),
                    Common.change(ResourceSupport.tr("message-content")), MessageType.ERROR);
        });

        JButton btn3 = new JButton(Common.change(ResourceSupport.tr("message_warning")));
        btn3.addActionListener(e -> {
            SwingService.messageService.showMessage(Common.change(ResourceSupport.tr("message_title")),
                    Common.change(ResourceSupport.tr("message-content")), MessageType.WARNING);
        });

        Common.addComponent(panel, btn0, 0, 1, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, btn1, 0, 2, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, btn2, 0, 3, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, btn3, 0, 4, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);

        this.add(panel);
    }
}
