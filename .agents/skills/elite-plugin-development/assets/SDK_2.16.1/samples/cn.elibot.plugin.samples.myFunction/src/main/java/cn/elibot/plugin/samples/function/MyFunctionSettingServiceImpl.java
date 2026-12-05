package cn.elibot.plugin.samples.function;

import cn.elibot.plugin.samples.function.resource.ResourceSupport;
import cn.elibot.robot.plugin.contribution.configuration.ConfigurationAPIProvider;
import cn.elibot.robot.plugin.contribution.configuration.ConfigurationViewAPIProvider;
import cn.elibot.robot.plugin.contribution.configuration.ContributionConfiguration;
import cn.elibot.robot.plugin.contribution.configuration.SwingConfigurationNodeService;
import cn.elibot.robot.plugin.domain.data.DataModelWrapper;

import java.util.Locale;

public class MyFunctionSettingServiceImpl implements SwingConfigurationNodeService<MyFunctionContribution, MyFunctionNodeView> {
    @Override
    public void configureContribution(ContributionConfiguration contributionConfiguration) {
    }

    @Override
    public String getTitle(Locale locale) {
        return ResourceSupport.tr(locale, "plugin_title");
    }

    @Override
    public MyFunctionNodeView createView(ConfigurationViewAPIProvider viewApiProvider) {
        return new MyFunctionNodeView(viewApiProvider);
    }

    @Override
    public MyFunctionContribution createConfigurationNode(ConfigurationAPIProvider configurationApiProvider,
                                                          MyFunctionNodeView myConfigurationContributionView,
                                                          DataModelWrapper context) {
        return new MyFunctionContribution(configurationApiProvider, myConfigurationContributionView, context);
    }
}
