package cn.elibot.plugin.samples.myconfiguration.impl;

import cn.elibot.plugin.samples.myconfiguration.conversion.TestPluginConversionStrategy;
import cn.elibot.plugin.samples.myconfiguration.resource.ResourceSupport;
import cn.elibot.robot.commons.lang.resource.LocaleProvider;
import cn.elibot.robot.plugin.contribution.configuration.SwingConfigurationNodeService;
import cn.elibot.robot.plugin.domain.persistence.PluginConversionStrategy;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;
import org.osgi.framework.ServiceRegistration;

public class Activator implements BundleActivator {
    private ServiceRegistration<SwingConfigurationNodeService> registration;
    private ServiceRegistration<PluginConversionStrategy> reg;

    @Override
    public void start(BundleContext context) {
        ServiceReference<LocaleProvider> localeProviderServiceReference = context.getServiceReference(LocaleProvider.class);
        if (localeProviderServiceReference != null) {
            LocaleProvider localeProvider = context.getService(localeProviderServiceReference);
            if (localeProvider != null) {
                ResourceSupport.setLocaleProvider(localeProvider);
            }
        }
        this.registration =
            context.registerService(SwingConfigurationNodeService.class, new MyConfigurationSettingServiceImpl(), null);
        this.reg = context.registerService(PluginConversionStrategy.class, new TestPluginConversionStrategy(), null);
        System.out.println("cn.elibot.plugin.samples.configuration says Hello World!");
    }

    @Override
    public void stop(BundleContext context) {
        this.registration.unregister();
        this.reg.unregister();
        System.out.println("cn.elibot.plugin.samples.configuration says Goodbye World!");
    }
}
