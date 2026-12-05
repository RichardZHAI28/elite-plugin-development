package cn.elibot.plugin.samples.tooliolocker;

import cn.elibot.robot.plugin.contribution.configuration.ConfigurationAPIProvider;
import cn.elibot.robot.plugin.contribution.configuration.ConfigurationViewAPIProvider;
import cn.elibot.robot.plugin.contribution.configuration.ContributionConfiguration;
import cn.elibot.robot.plugin.contribution.configuration.SwingConfigurationNodeService;
import cn.elibot.robot.plugin.domain.data.DataModelWrapper;

import java.util.Locale;

public class MyToolIOLockerSettingServiceImpl implements SwingConfigurationNodeService<MyToolIOLockerContribution, MyToolIOLockerNodeView> {

    @Override
    public void configureContribution(ContributionConfiguration contributionConfiguration) {
    }

    @Override
    public String getTitle(Locale locale) {
        String title = "I/O Locker";
        if (locale.getLanguage().equals(Locale.CHINA.getLanguage())) {
            title = "I/O Locker";
        }
        return title;
    }

    @Override
    public MyToolIOLockerNodeView createView(ConfigurationViewAPIProvider viewApiProvider) {
        return new MyToolIOLockerNodeView();
    }

    @Override
    public MyToolIOLockerContribution createConfigurationNode(ConfigurationAPIProvider configurationApiProvider,
                                                              MyToolIOLockerNodeView myToolIoLockerNodeView,
                                                              DataModelWrapper context) {
        return new MyToolIOLockerContribution(configurationApiProvider, myToolIoLockerNodeView, context);
    }
}
