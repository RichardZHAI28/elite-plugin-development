package cn.elibot.plugin.samples.navbar;

import cn.elibot.plugin.samples.navbar.resource.ResourceSupport;
import cn.elibot.robot.commons.lang.resource.LocaleProvider;
import cn.elibot.robot.plugin.contribution.navbar.NavbarService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;

public class Activator implements BundleActivator {
    private ServiceReference<LocaleProvider> localeProviderServiceReference;

    @Override
    public void start(BundleContext bundleContext) {
        localeProviderServiceReference = bundleContext.getServiceReference(LocaleProvider.class);
        if (localeProviderServiceReference != null) {
            LocaleProvider localeProvider = bundleContext.getService(localeProviderServiceReference);
            if (localeProvider != null) {
                ResourceSupport.setLocaleProvider(localeProvider);
            }
        }
        bundleContext.registerService(NavbarService.class, new MyNavbarServiceImpl(), null);
        System.out.println("cn.elibot.plugin.samples.navbar says Hello World!");
    }

    @Override
    public void stop(BundleContext bundleContext) {
        System.out.println("cn.elibot.plugin.samples.navbar says Goodbye World!");
    }
}
