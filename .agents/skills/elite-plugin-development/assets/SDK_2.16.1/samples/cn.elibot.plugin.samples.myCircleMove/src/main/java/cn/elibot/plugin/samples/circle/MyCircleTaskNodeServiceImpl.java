package cn.elibot.plugin.samples.circle;

import cn.elibot.plugin.samples.circle.resource.ResourceSupport;
import cn.elibot.robot.commons.lang.resource.UTF8Control;
import cn.elibot.robot.plugin.contribution.task.*;

import java.util.Locale;
import java.util.ResourceBundle;

public class MyCircleTaskNodeServiceImpl implements SwingTaskNodeService<MyCircleTaskNodeContribution, MyCircleTaskNodeView> {
    @Override
    public String getId() {
        return "Circle";
    }

    @Override
    public String getTypeName(Locale locale) {
        return ResourceSupport.tr(locale,"Circle");
    }

    @Override
    public void configureContribution(TaskNodeFeatures taskNodeFeatures) {
        taskNodeFeatures.setChildrenAllowed(true);
        taskNodeFeatures.setDeprecated(false);
        taskNodeFeatures.setUserInsertable(true);
        taskNodeFeatures.setPlaceHolderRequired(false);
    }

    @Override
    public MyCircleTaskNodeView createView(TaskNodeViewApiProvider taskNodeViewApiProvider) {
        return new MyCircleTaskNodeView(taskNodeViewApiProvider);
    }

    @Override
    public MyCircleTaskNodeContribution createNode(TaskApiProvider taskApiProvider, TaskNodeDataModelWrapper taskNodeDataModelWrapper, boolean isCloningOrLoading) {
        return new MyCircleTaskNodeContribution(taskApiProvider, taskNodeDataModelWrapper);
    }
}
