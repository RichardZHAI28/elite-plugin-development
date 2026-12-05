package cn.elibot.plugin.samples.tooliolocker;

import cn.elibot.robot.plugin.contribution.configuration.ConfigurationAPIProvider;
import cn.elibot.robot.plugin.contribution.configuration.ConfigurationNodeContribution;
import cn.elibot.robot.plugin.domain.data.DataModelWrapper;
import cn.elibot.robot.plugin.domain.script.ScriptWriter;
import cn.elibot.robot.plugin.domain.system.toolio.ToolIoLockerModel;

public class MyToolIOLockerContribution implements ConfigurationNodeContribution {
    private final ToolIoLockerModel toolIoLockerModel;
    private final MyToolIoLocker myToolIOLocker;

    public MyToolIoLocker getToolIOLocker() {
        return myToolIOLocker;
    }

    public MyToolIOLockerContribution(ConfigurationAPIProvider configurationApiProvider, MyToolIOLockerNodeView view, DataModelWrapper model) {
        this.toolIoLockerModel = configurationApiProvider.getToolIoLockerModel();
        myToolIOLocker = new MyToolIoLocker();
        toolIoLockerModel.requestLocker(myToolIOLocker);
    }

    @Override
    public void onViewOpen() {
    }

    @Override
    public void onViewClose() {

    }

    @Override
    public void generateScript(ScriptWriter writer) {
    }

    @Override
    public void contributionDestruction() {
    }
}
