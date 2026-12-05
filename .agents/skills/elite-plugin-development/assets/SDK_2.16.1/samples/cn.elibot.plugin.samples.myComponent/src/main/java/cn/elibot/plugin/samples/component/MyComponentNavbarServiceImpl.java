package cn.elibot.plugin.samples.component;

import cn.elibot.plugin.samples.component.resource.ImageHelper;
import cn.elibot.plugin.samples.component.resource.ResourceSupport;
import cn.elibot.robot.plugin.contribution.navbar.NavbarContext;
import cn.elibot.robot.plugin.contribution.navbar.NavbarContribution;
import cn.elibot.robot.plugin.contribution.navbar.NavbarService;

public class MyComponentNavbarServiceImpl implements NavbarService {

    @Override
    public void configure(NavbarContext navbarContext) {
        navbarContext.setNavbarIcon(ImageHelper.loadImage("component.png"));
        navbarContext.setNavbarName(ResourceSupport.tr("menu_title"));
    }

    @Override
    public NavbarContribution createContribution() {
        return new MyComponentNavbarContributionImpl();
    }
}
