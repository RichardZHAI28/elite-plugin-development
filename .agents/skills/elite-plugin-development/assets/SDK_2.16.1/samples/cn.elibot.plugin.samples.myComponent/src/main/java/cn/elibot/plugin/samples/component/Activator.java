package cn.elibot.plugin.samples.component;

import cn.elibot.plugin.samples.component.resource.ResourceSupport;
import cn.elibot.robot.commons.lang.resource.LocaleProvider;
import cn.elibot.robot.plugin.contribution.navbar.NavbarService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;
import org.osgi.framework.ServiceRegistration;

/**
 * @author yuan
 */
public class Activator implements BundleActivator {
    private ServiceRegistration<NavbarService> registration;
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
        this.registration = context.registerService(NavbarService.class, new MyComponentNavbarServiceImpl(), null);
        System.out.println("cn.elibot.plugin.samples.component says Hello World!");
    }

    @Override
    public void stop(BundleContext context) {
        this.registration.unregister();
        System.out.println("cn.elibot.plugin.samples.component says Goodbye World!");
    }
}
