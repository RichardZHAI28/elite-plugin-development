package cn.elibot.plugin.samples.counter;

import cn.elibot.plugin.samples.counter.resource.ResourceSupport;
import cn.elibot.robot.commons.lang.resource.LocaleProvider;
import cn.elibot.robot.plugin.contribution.daemon.DaemonService;
import cn.elibot.robot.plugin.contribution.task.SwingTaskNodeService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;
import org.osgi.framework.ServiceRegistration;

public class Activator implements BundleActivator {
    private ServiceReference<LocaleProvider> localeProviderServiceReference;
    private ServiceRegistration<SwingTaskNodeService> registration;

    @Override
    public void start(BundleContext bundleContext) {
        localeProviderServiceReference = bundleContext.getServiceReference(LocaleProvider.class);
        if (localeProviderServiceReference != null) {
            LocaleProvider localeProvider = bundleContext.getService(localeProviderServiceReference);
            if (localeProvider != null) {
                ResourceSupport.setLocaleProvider(localeProvider);
            }
        }
        registration = bundleContext.registerService(SwingTaskNodeService.class, new MyCounterTaskNodeService(), null);
        System.out.println("cn.elibot.plugin.samples.counter says Hello World!");
    }

    @Override
    public void stop(BundleContext bundleContext) {
        this.registration.unregister();
        System.out.println("cn.elibot.plugin.samples.counter says Goodbye World!");
    }
}
