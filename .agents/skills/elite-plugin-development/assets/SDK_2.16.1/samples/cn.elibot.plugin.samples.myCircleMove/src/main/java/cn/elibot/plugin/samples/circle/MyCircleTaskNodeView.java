package cn.elibot.plugin.samples.circle;

import cn.elibot.plugin.samples.circle.resource.ResourceSupport;
import cn.elibot.robot.commons.lang.swing.HtmlUtils;
import cn.elibot.robot.plugin.contribution.task.SwingTaskNodeView;
import cn.elibot.robot.plugin.contribution.task.TaskApiProvider;
import cn.elibot.robot.plugin.contribution.task.TaskNodeViewApiProvider;
import cn.elibot.robot.plugin.domain.robot.RobotMovementService;
import cn.elibot.robot.plugin.domain.robot.setposition.SetPositionCallback;
import cn.elibot.robot.plugin.domain.robot.setposition.SetPositionCompleteEvent;
import cn.elibot.robot.plugin.domain.task.structure.TreeNode;
import cn.elibot.robot.plugin.domain.task.structure.TreeStructureException;
import cn.elibot.robot.plugin.ui.SwingService;
import cn.elibot.robot.plugin.ui.model.BaseKeyboardCallback;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MyCircleTaskNodeView implements SwingTaskNodeView<MyCircleTaskNodeContribution> {
    private static final Integer NUMBER_OF_WAYPOINTS = 16;
    private final TaskApiProvider taskApiProvider;
    private final ResourceSupport resourceSupport = new ResourceSupport();
    private MyCircleTaskNodeContribution contribution;
    private JTextField jTextField;

    public MyCircleTaskNodeView(TaskNodeViewApiProvider taskNodeViewApiProvider) {
        this.taskApiProvider = taskNodeViewApiProvider.getTaskApiProvider();
    }

    @Override
    public void buildUI(JPanel jPanel, final MyCircleTaskNodeContribution taskNodeContribution) {
        this.contribution = taskNodeContribution;

        JLabel describeLbl = new JLabel();
        describeLbl.setText(HtmlUtils.toHtml(ResourceSupport.tr("DescribeLbl_Text")));
        describeLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        describeLbl.setHorizontalAlignment(SwingUtilities.LEFT);

        JLabel label = new JLabel(ResourceSupport.tr("Circle_Number"));
        jTextField = new JTextField();
        this.jTextField.setPreferredSize(new Dimension(90, 32));
        this.jTextField.setMaximumSize(new Dimension(90, 32));
        this.jTextField.setMinimumSize(new Dimension(90, 32));
        this.jTextField.setText(String.valueOf(NUMBER_OF_WAYPOINTS));

        JButton addNodeBtn = createAddNodeBtn(contribution);
        JButton removeNodesBtn = createRemoveNodesBtn();
        jPanel.setLayout(new BorderLayout());
        JPanel paraPanel = new JPanel(new GridBagLayout());
        Box hbox = Box.createHorizontalBox();
        hbox.add(addNodeBtn);
        hbox.add(Box.createHorizontalStrut(40));
        hbox.add(removeNodesBtn);
        GridBagLayoutUtilities.addComponent(paraPanel, describeLbl, 0, 0, 2, 1, 0.0, 0.0, 10, 0, 0, 0, 1, 25);
        GridBagLayoutUtilities.addComponent(paraPanel, label, 0, 1, 1, 1, 0.0, 0.0, 10, 0, 0, 0, 1, 25);
        GridBagLayoutUtilities.addComponent(paraPanel, jTextField, 1, 1, 1, 1, 0.0, 0.0, 10, 5, 0, 0, 1, 25);
        GridBagLayoutUtilities.addComponent(paraPanel, hbox, 0, 2, 3, 1, 0.0, 0.0, 10, 0, 0, 0, 1, 25);
        jPanel.add(paraPanel, BorderLayout.NORTH);

        componentsAction();

    }

    private void componentsAction() {
        jTextField.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                int parseInt = "".equals(jTextField.getText().trim()) ? 0 : Integer.parseInt(jTextField.getText());
                SwingService.keyboardService.showNumberKeyboard(jTextField, parseInt, 3, 16, new BaseKeyboardCallback() {
                    @Override
                    public void onOk(Object value) {
                        jTextField.setText(value.toString());
                    }
                });
            }
        });
    }

    public void updateView(MyCircleTaskNodeContribution taskNodeContribution) {
        this.contribution = taskNodeContribution;
    }


    private JButton createRemoveNodesBtn() {
        JButton logicNodesBtn = new JButton(ResourceSupport.tr("Remove_Circle"));
        SwingService.buttonUiService.setPrimaryUi(logicNodesBtn);
        logicNodesBtn.addActionListener(e -> {
            TreeNode treeNode = MyCircleTaskNodeView.this.taskApiProvider.getTaskModel().getContributionTreeNode(MyCircleTaskNodeView.this.contribution);
            try {
                TreeNode root = treeNode.getParent();
                root.removeChild(treeNode);
            } catch (TreeStructureException ex) {
                ex.printStackTrace();
            }
        });

        return logicNodesBtn;
    }

    private JButton createAddNodeBtn(MyCircleTaskNodeContribution taskNodeContribution) {
        JButton basicNodesBtn = new JButton(ResourceSupport.tr("Set_Circle"));
        SwingService.buttonUiService.setPrimaryUi(basicNodesBtn);
        basicNodesBtn.addActionListener(e -> {
            taskApiProvider.getConfigurationApi().getRobotMovementService().requestUserToSetPosition(new RobotMovementService.ViewState(), new SetPositionCallback() {
                @Override
                public void onComplete(SetPositionCompleteEvent setPositionCompleteEvent) {
                    contribution.setPointNum(jTextField.getText());
                    contribution.selectCenterPoint();
                }
            });
        });
        return basicNodesBtn;
    }
}
