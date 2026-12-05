package cn.elibot.plugin.samples.component;

import cn.elibot.plugin.samples.component.panel.*;
import cn.elibot.plugin.samples.component.resource.ResourceSupport;
import cn.elibot.robot.commons.lang.swing.ThemeUtils;
import cn.elibot.robot.plugin.contribution.navbar.NavbarContribution;
import cn.elibot.robot.plugin.ui.SwingService;
import cn.elibot.robot.plugin.ui.model.AccordionModel;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MyComponentNavbarContributionImpl implements NavbarContribution {

    @Override
    public void buildUI(JPanel panel) {
        panel.setLayout(new BorderLayout());
        JPanel mainPane = new JPanel(new CardLayout());
        mainPane.setBackground(ThemeUtils.LIGHT_WHITE);
        mainPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        mainPane.add(new FontPanel(), Common.change(ResourceSupport.tr("base_font")));
        mainPane.add(new ButtonPanel(), Common.change(ResourceSupport.tr("base_button")));
        mainPane.add(new SwitchPanel(), Common.change(ResourceSupport.tr("base_switch")));
        mainPane.add(new SeniorPanel(), Common.change(ResourceSupport.tr("senior_senior")));
        mainPane.add(new KeyboardPanel(), Common.change(ResourceSupport.tr("senior_keyboard")));
        mainPane.add(new MessagePanel(), Common.change(ResourceSupport.tr("senior_message")));
        mainPane.add(new DialogPanel(), Common.change(ResourceSupport.tr("senior_dialog")));
        mainPane.add(new TipPanel(), Common.change(ResourceSupport.tr("senior_tip")));

        CardLayout cl = (CardLayout) (mainPane.getLayout());
        DefaultListModel<String> listModel = new DefaultListModel<>();
        listModel.addElement(Common.change(ResourceSupport.tr("base_font")));
        listModel.addElement(Common.change(ResourceSupport.tr("base_button")));
        listModel.addElement(Common.change(ResourceSupport.tr("base_switch")));
        JList<String> list = new JList<String>(listModel) {
            @Override
            public int locationToIndex(Point location) {
                int index = super.locationToIndex(location);
                if (index != -1 && !getCellBounds(index, index).contains(location)) {
                    return -1;
                } else {
                    return index;
                }
            }
        };
        list.addListSelectionListener(e -> cl.show(mainPane, list.getSelectedValue()));

        DefaultListModel<String> listModel1 = new DefaultListModel<>();
        listModel1.addElement(Common.change(ResourceSupport.tr("senior_senior")));
        listModel1.addElement(Common.change(ResourceSupport.tr("senior_keyboard")));
        listModel1.addElement(Common.change(ResourceSupport.tr("senior_message")));
        listModel1.addElement(Common.change(ResourceSupport.tr("senior_dialog")));
        listModel1.addElement(Common.change(ResourceSupport.tr("senior_tip")));
        JList<String> list1 = new JList<String>(listModel1) {
            @Override
            public int locationToIndex(Point location) {
                int index = super.locationToIndex(location);
                if (index != -1 && !getCellBounds(index, index).contains(location)) {
                    return -1;
                } else {
                    return index;
                }
            }
        };
        list1.addListSelectionListener(e -> cl.show(mainPane, list1.getSelectedValue()));
        List<AccordionModel> amList = new ArrayList<>();
        amList.add(new AccordionModel(Common.change(ResourceSupport.tr("main_base")), list));
        amList.add(new AccordionModel(Common.change(ResourceSupport.tr("main_senior")), list1));
        JComponent accordion = SwingService.accordionService.showAccordion(amList);
        accordion.addPropertyChangeListener("tab", evt -> cl.show(mainPane, evt.getNewValue().toString()));

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, true, accordion, mainPane);
        splitPane.setDividerLocation(180);
        splitPane.setOneTouchExpandable(true);
        panel.add(splitPane, BorderLayout.CENTER);
        // card展示页面
        cl.show(mainPane, Common.change(ResourceSupport.tr("base_font")));
    }

    @Override
    public void openView() {
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println(this.getClass());
        System.out.println("Plugin Navbar is opened.");
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++");
    }

    @Override
    public void closeView() {
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println(this.getClass());
        System.out.println("Plugin Navbar is closed.");
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++");
    }


}
