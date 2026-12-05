package cn.elibot.plugin.samples.circle;

import cn.elibot.plugin.samples.circle.resource.ResourceSupport;
import cn.elibot.robot.commons.lang.resource.LocaleProvider;
import cn.elibot.robot.plugin.contribution.task.SwingTaskNodeService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;

public class Activator implements BundleActivator {

    @Override
    public void start(BundleContext bundleContext) {
        ServiceReference<LocaleProvider> localeProviderServiceReference = bundleContext.getServiceReference(LocaleProvider.class);
        if (localeProviderServiceReference != null) {
            LocaleProvider localeProvider = bundleContext.getService(localeProviderServiceReference);
            if (localeProvider != null) {
                ResourceSupport.setLocaleProvider(localeProvider);
            }
        }
        bundleContext.registerService(SwingTaskNodeService.class, new MyCircleTaskNodeServiceImpl(), null);
        System.out.println("cn.elibot.plugin.samples.circle says Hello World!");
    }

    @Override
    public void stop(BundleContext bundleContext) {
        System.out.println("cn.elibot.plugin.samples.circle says Goodbye World!");
    }
}
