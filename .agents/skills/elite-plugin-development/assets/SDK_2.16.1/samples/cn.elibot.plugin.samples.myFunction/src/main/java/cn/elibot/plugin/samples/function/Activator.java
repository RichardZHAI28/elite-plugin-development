package cn.elibot.plugin.samples.function;

import cn.elibot.plugin.samples.function.resource.ResourceSupport;
import cn.elibot.robot.commons.lang.resource.LocaleProvider;
import cn.elibot.robot.plugin.contribution.configuration.SwingConfigurationNodeService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;
import org.osgi.framework.ServiceRegistration;

public class Activator implements BundleActivator {
    private ServiceRegistration<SwingConfigurationNodeService> registration;
    private ServiceReference<LocaleProvider> localeProviderServiceReference;

    @Override
    public void start(BundleContext context) {
        localeProviderServiceReference = context.getServiceReference(LocaleProvider.class);
        if (localeProviderServiceReference != null) {
            LocaleProvider localeProvider = context.getService(localeProviderServiceReference);
            if (localeProvider != null) {
                ResourceSupport.setLocaleProvider(localeProvider);
            }
        }
        this.registration = context.registerService(SwingConfigurationNodeService.class, new MyFunctionSettingServiceImpl(), null);
        System.out.println("cn.elibot.plugin.samples.function says Hello World!");
    }

    @Override
    public void stop(BundleContext context) {
        this.registration.unregister();
        System.out.println("cn.elibot.plugin.samples.function says Goodbye World!");
    }
}
