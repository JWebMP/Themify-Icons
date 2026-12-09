package com.jwebmp.plugins.themify.icons;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.core.plugins.PluginStatus;
import com.jwebmp.core.services.IPage;
import com.jwebmp.core.services.IPageConfigurator;

/**
 * Page configurator for Themify Icons: registers the {@code @line-ui/themify-icons} npm package and its stylesheet with
 * the Angular build; the page itself is left unchanged.
 */
@PluginInformation(
        pluginName = "Themify Icons",
        pluginUniqueName = "themify-icons",
        pluginDescription =
                "Themify Icons is a complete set of 350+ pixel-perfect, hand-crafted icons inspired by Apple iOS 7. 100% free for personal and commercial use.",
        pluginVersion = "1.0.0-alpha.0",
        pluginDependancyUniqueIDs = "",
        pluginCategories = "icons, ui",
        pluginSubtitle = "Themify Icons is a complete set of icons for use in web design and apps",
        pluginGitUrl = "https://github.com/JWebMP/JWebMP",
        pluginSourceUrl = "https://themify.me/themify-icons",
        pluginWikiUrl = "https://github.com/JWebMP/JWebMP/wiki",
        pluginOriginalHomepage = "https://themify.me/themify-icons",
        pluginDownloadUrl = "https://mvnrepository.com/artifact/com.jwebmp.plugins/themify-icons",
        pluginIconUrl = "",
        pluginIconImageUrl = "",
        pluginLastUpdatedDate = "2026/05/09",
        pluginGroupId = "com.jwebmp.plugins",
        pluginArtifactId = "themify-icons",
        pluginModuleName = "com.jwebmp.plugins.themify.icons",
        pluginStatus = PluginStatus.Released)
@TsDependency(value = "@line-ui/themify-icons", version = "1.0.0-alpha.0")
@NgStyleSheet("node_modules/@line-ui/themify-icons/css/themify-icons.css")
public class ThemifyIconsPageConfigurator implements IPageConfigurator<ThemifyIconsPageConfigurator> {
    /**
     * Leaves the page untouched; the dependency and stylesheet are contributed by the class annotations.
     *
     * @param page the page being configured
     * @return the same page
     */
    @Override
    public IPage<?> configure(IPage<?> page) {
        return page;
    }

    /**
     * Always enabled.
     *
     * @return true
     */
    @Override
    public boolean enabled() {
        return true;
    }
}
