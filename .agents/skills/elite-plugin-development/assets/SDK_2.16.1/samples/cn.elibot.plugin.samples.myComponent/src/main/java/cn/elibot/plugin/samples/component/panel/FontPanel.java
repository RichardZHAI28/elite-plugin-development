package cn.elibot.plugin.samples.component.panel;

import cn.elibot.plugin.samples.component.resource.ResourceSupport;
import cn.elibot.robot.commons.lang.swing.FontUtils;

import javax.swing.*;
import java.awt.*;

public class FontPanel extends JPanel {
    public FontPanel() {
        JPanel panel = new JPanel(new GridBagLayout());

        JLabel l1 = new JLabel(String.format(ResourceSupport.tr("font_level"), 1, 1));
        l1.setFont(FontUtils.H1_FONT);
        JLabel l11 = new JLabel(String.format(ResourceSupport.tr("font_bold_level"), 1, 1));
        l11.setFont(FontUtils.H1_BOLD_FONT);

        JLabel l2 = new JLabel(String.format(ResourceSupport.tr("font_level"), 2, 2));
        l2.setFont(FontUtils.H2_FONT);
        JLabel l21 = new JLabel(String.format(ResourceSupport.tr("font_bold_level"), 2, 2));
        l21.setFont(FontUtils.H2_BOLD_FONT);

        JLabel l3 = new JLabel(String.format(ResourceSupport.tr("font_level"), 3, 3));
        l3.setFont(FontUtils.H3_FONT);
        JLabel l31 = new JLabel(String.format(ResourceSupport.tr("font_bold_level"), 3, 3));
        l31.setFont(FontUtils.H3_BOLD_FONT);

        JLabel l4 = new JLabel(String.format(ResourceSupport.tr("font_level"), 4, 4));
        l4.setFont(FontUtils.H4_FONT);
        JLabel l41 = new JLabel(String.format(ResourceSupport.tr("font_bold_level"), 4, 4));
        l41.setFont(FontUtils.H4_BOLD_FONT);

        JLabel l5 = new JLabel(String.format(ResourceSupport.tr("font_level"), 5, 5));
        l5.setFont(FontUtils.H5_FONT);
        JLabel l51 = new JLabel(String.format(ResourceSupport.tr("font_bold_level"), 5, 5));
        l51.setFont(FontUtils.H5_BOLD_FONT);

        JLabel l6 = new JLabel(ResourceSupport.tr("default_body"));
        l6.setFont(FontUtils.NORMAL_FONT);
        JLabel l61 = new JLabel(ResourceSupport.tr("default_bold_body"));
        l61.setFont(FontUtils.NORMAL_BOLD_FONT);

        JLabel l7 = new JLabel(ResourceSupport.tr("small_font"));
        l7.setFont(FontUtils.SMALL_FONT);
        JLabel l71 = new JLabel(ResourceSupport.tr("small_bold_font"));
        l71.setFont(FontUtils.SMALL_BOLD_FONT);


        Common.addComponent(panel, l1, 0, 1, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l11, 0, 2, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l2, 0, 3, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l21, 0, 4, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l3, 0, 5, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l31, 0, 6, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l4, 0, 7, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l41, 0, 8, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l5, 0, 9, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l51, 0, 10, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l6, 0, 11, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l61, 0, 12, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l7, 0, 13, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);
        Common.addComponent(panel, l71, 0, 14, 1, 1, 16, 0, 0.0D, 0.0D, 2, 10);

        this.add(panel);
    }
}
