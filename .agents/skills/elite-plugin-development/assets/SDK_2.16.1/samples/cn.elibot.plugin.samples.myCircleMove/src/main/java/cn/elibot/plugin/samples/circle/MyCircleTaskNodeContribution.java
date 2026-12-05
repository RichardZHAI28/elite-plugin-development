package cn.elibot.plugin.samples.circle;

import cn.elibot.plugin.samples.circle.resource.ImageHelper;
import cn.elibot.plugin.samples.circle.resource.ResourceSupport;
import cn.elibot.robot.commons.lang.StringUtils;
import cn.elibot.robot.plugin.contribution.task.TaskApiProvider;
import cn.elibot.robot.plugin.contribution.task.TaskNodeContribution;
import cn.elibot.robot.plugin.contribution.task.TaskNodeDataModelWrapper;
import cn.elibot.robot.plugin.domain.frame.Frame;
import cn.elibot.robot.plugin.domain.frame.RobotBaseFrame;
import cn.elibot.robot.plugin.domain.script.ScriptWriter;
import cn.elibot.robot.plugin.domain.task.TaskExtensionNodeViewProvider;
import cn.elibot.robot.plugin.domain.task.listener.*;
import cn.elibot.robot.plugin.domain.task.nodes.ParameterIllegalException;
import cn.elibot.robot.plugin.domain.task.nodes.TaskNodeFactory;
import cn.elibot.robot.plugin.domain.task.nodes.builtin.MoveNode;
import cn.elibot.robot.plugin.domain.task.nodes.builtin.WaypointNode;
import cn.elibot.robot.plugin.domain.task.nodes.builtin.move.MoveNodeConfig;
import cn.elibot.robot.plugin.domain.task.nodes.builtin.move.parameter.TCPSelection;
import cn.elibot.robot.plugin.domain.task.nodes.builtin.waypoint.MotionSelection;
import cn.elibot.robot.plugin.domain.task.nodes.builtin.waypoint.TransitionSelection;
import cn.elibot.robot.plugin.domain.task.nodes.builtin.waypoint.WaypointNodeConfig;
import cn.elibot.robot.plugin.domain.task.nodes.builtin.waypoint.WaypointNodeConfigFactory;
import cn.elibot.robot.plugin.domain.task.structure.TreeNode;
import cn.elibot.robot.plugin.domain.task.structure.TreeStructureException;
import cn.elibot.robot.plugin.domain.value.*;
import cn.elibot.robot.plugin.domain.value.expression.Expression;
import cn.elibot.robot.plugin.domain.value.expression.ExpressionService;
import cn.elibot.robot.plugin.domain.value.expression.IllegalExpressionException;
import cn.elibot.robot.plugin.domain.variable.TaskVariable;
import cn.elibot.robot.plugin.domain.variable.Variable;
import cn.elibot.robot.plugin.domain.variable.VariableException;
import cn.elibot.robot.plugin.domain.variable.VariableService;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MyCircleTaskNodeContribution implements TaskNodeContribution, ContributionInsertedListener, ContributionRemovedListener, ContributionLoadCompletedListener, Circle {
    private static final ImageIcon NODE_ICON = ImageHelper.loadImage("circle.png");
    private static final String DEFINED_KEY = "is_defined";
    private static final String CENTER_POSITION = "center_pose";
    private static final double SHARED_TOOL_SPEED = 250;
    private static final double SHARED_TOOL_ACCELERATION = 1200;
    private static final double HORIZONTAL_RADIUS_IN_MM = 200.0;
    private static final int NUMBER_OF_WAYPOINTS = 16;
    private static final String SELECTED_VAR = "selected_var";
    private final String pointNumKey = "PointNumKey";
    private final ExpressionService expressionService;
    private final TaskApiProvider taskApiProvider;
    private final List<WaypointNode> waypointNodes = new ArrayList<>();
    private final TaskNodeDataModelWrapper taskNodeDataModelWrapper;
    private final VariableService variableService;
    private WaypointNodeConfigFactory waypointNodeConfigFactory;
    private TreeNode moveTreeNode;
    private MoveNode moveNode;
    private MyCircleTaskNodeView view;

    public MyCircleTaskNodeContribution(TaskApiProvider taskApiProvider, TaskNodeDataModelWrapper taskNodeDataModelWrapper) {
        this.taskApiProvider = taskApiProvider;
        this.taskNodeDataModelWrapper = taskNodeDataModelWrapper;
        this.variableService = this.taskApiProvider.getVariableService();
        this.expressionService = this.taskApiProvider.getExpressionService();
    }

    public TaskNodeDataModelWrapper geTaskNodeDataModelWrapper() {
        return this.taskNodeDataModelWrapper;
    }

    public void selectCenterPoint() {
        Pose pose = taskApiProvider.getConfigurationApi().getRobotMovementService().getCurrentTCPPose();
        JointPositions jointPositions = taskApiProvider.getConfigurationApi().getRobotMovementService().getCurrentJointPositions();
        // 清除所有节点
        removeNodes();
        // 创造所有节点
        createNodes();
        // 为节点设置属性
        configureMoveNode();
        // 设置圆环外节点位置
        adjustWaypointsToCenterPoint(pose, jointPositions);
        System.out.println("Set robot position on complete.");
    }

    private void removeNodes() {
        TreeNode treeNode = this.taskApiProvider.getTaskModel().getContributionTreeNode(this);
        try {
            for (TreeNode node : treeNode.getChildren()) {
                treeNode.removeChild(node);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createNodes() {
        TreeNode treeNode = this.taskApiProvider.getTaskModel().getContributionTreeNode(this);
        TaskNodeFactory factory = this.taskApiProvider.getTaskModel().getTaskNodeFactory();
        moveNode = factory.createMoveNode();
        try {
            moveTreeNode = treeNode.addChild(moveNode);
            waypointNodes.clear();
            for (int i = 1; i <= Integer.parseInt(getPointNum()); i++) {
                addWayPointNode(i);
            }
        } catch (TreeStructureException e) {
            e.printStackTrace();
        }
    }

    private void addWayPointNode(Integer i) {
        TaskNodeFactory factory = this.taskApiProvider.getTaskModel().getTaskNodeFactory();
        try {
            WaypointNode waypointNode = factory.createWaypointNodeWithBaseName("EllipsePos" + i);
            moveTreeNode.addChild(waypointNode);
            waypointNodes.add(waypointNode);
        } catch (TreeStructureException treeStructureException) {
            treeStructureException.printStackTrace();
        }
    }

    private void configureMoveNode() {
        ValueFactory valueFactory = this.taskApiProvider.getValueFactory();
        Speed speed = valueFactory.createSpeed(SHARED_TOOL_SPEED, Speed.Unit.MM_S);
        Acceleration acceleration = valueFactory.createAcceleration(SHARED_TOOL_ACCELERATION, Acceleration.Unit.MM_S2);
        Length length = valueFactory.createLength(23.0D, Length.Unit.MM);
        TCPSelection tcpSelection = moveNode.getTCPSelectionFactory().createIgnoreActiveTCPSelection();
        RobotBaseFrame baseFrame = taskApiProvider.getFrameModel().getBaseFrame();
        MoveNodeConfig moveNodeConfig = null;
        try {
            moveNodeConfig = moveNode.getConfigBuilderFactory().createMovePConfigBuilder()
                    .setToolSpeed(speed)
                    .setTransitionRadius(length)
                    .setToolAcceleration(acceleration)
                    .setTCPSelection(tcpSelection)
                    .setFrame(baseFrame).build();
        } catch (ParameterIllegalException e) {
            e.printStackTrace();
        }
        moveNode.setConfig(moveNodeConfig);
    }


    private void adjustWaypointsToCenterPoint(Pose startPose, JointPositions jointPositions) {
        taskNodeDataModelWrapper.setPose(CENTER_POSITION, startPose);
        try {
            configureWaypointNodes(startPose, jointPositions);
            setDefined(true);
        } catch (IllegalArgumentException e) {
            setDefined(false);
            resetWaypointNodes();
        }
    }

    private void lockTreeNodes() {
        TreeNode treeNode = this.taskApiProvider.getTaskModel().getContributionTreeNode(this);
        treeNode.setChildSequenceLocked(true);
        moveTreeNode.setChildSequenceLocked(true);
    }

    private void resetWaypointNodes() {
        TransitionSelection inheritedTransitionSelection = waypointNodeConfigFactory.createInheritedTransitionSelection();
        MotionSelection inheritedMotion = waypointNodeConfigFactory.createInheritedMotion();
        for (WaypointNode waypointNode : waypointNodes) {
            WaypointNodeConfig waypointNodeConfig = waypointNodeConfigFactory
                    .createFixedPositionConfig(inheritedTransitionSelection, inheritedMotion);
            waypointNode.setConfig(waypointNodeConfig);
        }
    }

    private void configureWaypointNodes(Pose centerPose, JointPositions jointPositions) {
        // adjust orientation according to base
        double baseAngle = jointPositions.getAllJointPositions()[0].getAngle(Angle.Unit.RAD) + (Math.PI / 2);
        double xContribution = Math.cos(baseAngle);
        double yContribution = Math.sin(baseAngle);

        double angle = -Math.PI;
        double angularStepDistance = (2 * Math.PI) / (double) Integer.parseInt(getPointNum());

        for (WaypointNode waypointNode : waypointNodes) {
            angle += angularStepDistance;
            double offsetX = Math.cos(angle) * HORIZONTAL_RADIUS_IN_MM * xContribution;
            double offsetY = Math.cos(angle) * HORIZONTAL_RADIUS_IN_MM * yContribution;
            double offsetZ = Math.sin(-angle) * HORIZONTAL_RADIUS_IN_MM;

            WaypointNodeConfig newWaypointNodeConfig = createWaypointConfig(waypointNode, centerPose, jointPositions, offsetX,
                    offsetY, offsetZ);
            waypointNode.setConfig(newWaypointNodeConfig);
        }
    }

    private WaypointNodeConfig createWaypointConfig(WaypointNode waypointNode, Pose centerPose, JointPositions jointPositions, double xOffsetInMM,
                                                    double yOffsetInMM, double zOffsetInMM) {
        waypointNodeConfigFactory = waypointNode.getWaypointNodeConfigFactory();
        MotionSelection inheritedMotion = this.waypointNodeConfigFactory.createInheritedMotion();
        TransitionSelection inheritedTransitionSelection = this.waypointNodeConfigFactory.createInheritedTransitionSelection();
        Pose pose = createPoseUsingCenterPoseAndOffset(centerPose, xOffsetInMM, yOffsetInMM, zOffsetInMM,
                Length.Unit.MM);

        return this.waypointNodeConfigFactory.createFixedPositionConfig(pose, jointPositions, inheritedMotion,
                inheritedTransitionSelection);
    }

    private Pose createPoseUsingCenterPoseAndOffset(Pose pose, double xOffset, double yOffset, double zOffset,
                                                    Length.Unit unit) {
        double x = pose.getPosition().getX(unit) + xOffset;
        double y = pose.getPosition().getY(unit) + yOffset;
        double z = pose.getPosition().getZ(unit) + zOffset;
        double rx = pose.getRotation().getRx(Angle.Unit.RAD);
        double ry = pose.getRotation().getRy(Angle.Unit.RAD);
        double rz = pose.getRotation().getRz(Angle.Unit.RAD);
        ValueFactory valueFactory = this.taskApiProvider.getValueFactory();
        return valueFactory.createPose(x, y, z, rx, ry, rz, unit, Angle.Unit.RAD);
    }

    @Override
    public String getDisplayOnTree(Locale locale) {
        Variable variable = getSelectedVariable();
        if (variable == null) {
            return ResourceSupport.tr(locale, "Circle");
        } else {
            return ResourceSupport.tr(locale, "Circle") + " : " + variable.getDisplayName();
        }
    }

    @Override
    public String getTitle() {
        return ResourceSupport.tr("Circle");
    }

    @Override
    public Icon getNodeIcon() {
        return NODE_ICON;
    }

    @Override
    public boolean isDefined() {
        return this.taskNodeDataModelWrapper.getBoolean("is_defined") != null && this.taskNodeDataModelWrapper.getBoolean("is_defined");
    }

    private void setDefined(boolean defined) {
        taskNodeDataModelWrapper.setBoolean(DEFINED_KEY, defined);
    }

    @Override
    public void onViewOpen() {
        this.view.updateView(this);
    }

    @Override
    public void onViewClose() {

    }

    @Override
    public void generateScript(ScriptWriter scriptWriter) {
        scriptWriter.writeChildren();
    }

    @Override
    public void setTaskNodeContributionViewProvider(TaskExtensionNodeViewProvider taskExtensionNodeViewProvider) {
        this.view = (MyCircleTaskNodeView) taskExtensionNodeViewProvider.get();
    }

    public Variable getSelectedVariable() {
        return taskNodeDataModelWrapper.getVariable(SELECTED_VAR);
    }

    public String getString(String identify) {
        return taskNodeDataModelWrapper.getString(identify);
    }

    public TaskVariable createGlobalVariable(String variableName) {
        TaskVariable variable = null;
        try {
            variable = this.variableService.getVariableFactory().createTaskVariable(variableName, this.expressionService.createExpressionConstructor().appendTokenCell("0", "0").construct());
        } catch (VariableException | IllegalExpressionException e) {
            e.printStackTrace();
        }

        return variable;
    }

    public void setVariable(final Variable variable) {
        this.taskApiProvider.getUndoRedoManager().recordChanges(() -> taskNodeDataModelWrapper.setVariable(SELECTED_VAR, variable));
        Frame frame = this.taskApiProvider.getFrameModel().getBaseFrame();
        try {
            Expression expression = this.taskApiProvider.getExpressionService().createExpressionConstructor().appendFrame(frame).appendGreaterOrEqualSymbol().appendCharCell('1').construct();
            taskNodeDataModelWrapper.setExpression("exp", expression);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onInserted(ContributionInsertedContext insertedContext) {
        System.out.println("Counter is inserted");
    }

    @Override
    public void loadComplete(ContributionLoadCompleteContext completeContext) {
        System.out.println("Counter has been loaded in task tree model");
    }

    @Override
    public void onRemoved(ContributionRemovedContext contributionRemovedContext) {
        System.out.println("Counter is removed");
    }

    public String getPointNum() {
        String str = taskNodeDataModelWrapper.getString(pointNumKey);
        if (StringUtils.isNullOrEmpty(str)) {
            str = String.valueOf(NUMBER_OF_WAYPOINTS);
            taskNodeDataModelWrapper.setString(pointNumKey, str);
        }
        return str;
    }

    @Override
    public void setPointNum(String num) {
        taskNodeDataModelWrapper.remove(pointNumKey);
        taskNodeDataModelWrapper.setString(pointNumKey, num);
    }
}
