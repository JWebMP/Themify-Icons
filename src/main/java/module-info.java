module com.jwebmp.plugins.themify.icons {
    exports com.jwebmp.plugins.themify.icons;

    requires com.jwebmp.core;
    requires com.jwebmp.core.base.angular.client;
    requires com.guicedee.guicedinjection;

    provides com.jwebmp.core.services.IPageConfigurator with
            com.jwebmp.plugins.themify.icons.ThemifyIconsPageConfigurator;
    provides com.guicedee.client.services.config.IGuiceScanModuleExclusions with
            com.jwebmp.plugins.themify.icons.implementations.ThemifyIconsExclusionsModule;

    opens com.jwebmp.plugins.themify.icons to
            tools.jackson.databind,
            com.jwebmp.core;

    provides com.guicedee.client.services.config.IGuiceScanJarExclusions with
            com.jwebmp.plugins.themify.icons.implementations.ThemifyIconsExclusionsModule;
}
