package cn.elibot.plugin.samples.navbar;

import cn.elibot.plugin.samples.navbar.resource.ImageHelper;
import cn.elibot.plugin.samples.navbar.resource.ResourceSupport;
import cn.elibot.robot.plugin.contribution.navbar.NavbarContext;
import cn.elibot.robot.plugin.contribution.navbar.NavbarService;

/**
 * @author ELITECO SDK API
 */
public class MyNavbarServiceImpl implements NavbarService {
    @Override
    public void configure(NavbarContext context) {
        context.setNavbarIcon(ImageHelper.loadImage("navbar.png"));
        context.setNavbarName(ResourceSupport.tr("hello_world"));
    }

    @Override
    public MyNavbarContributionImpl createContribution() {
        return new MyNavbarContributionImpl();
    }
}
