package cn.elibot.plugin.samples.myconfiguration;

import cn.elibot.robot.plugin.contribution.configuration.ConfigurationAPIProvider;

/**
 * @author ELITECO SDK API
 */
public class ApiUtils {
    private static ConfigurationAPIProvider apiProvider;

    public static ConfigurationAPIProvider apiProvider() {
        return apiProvider;
    }

    public static void setApiProvider(ConfigurationAPIProvider apiProvider) {
        ApiUtils.apiProvider = apiProvider;
    }
}
