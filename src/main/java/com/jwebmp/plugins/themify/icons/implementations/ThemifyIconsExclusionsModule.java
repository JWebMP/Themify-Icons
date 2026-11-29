package com.jwebmp.plugins.themify.icons.implementations;

import com.guicedee.client.services.config.IGuiceScanModuleExclusions;
import com.guicedee.client.services.config.IGuiceScanJarExclusions;
import java.util.LinkedHashSet;
import java.util.Set;

/** SPI services and direct resource access do not require scanning this library. */
public class ThemifyIconsExclusionsModule
        implements IGuiceScanModuleExclusions<ThemifyIconsExclusionsModule>,
                IGuiceScanJarExclusions<ThemifyIconsExclusionsModule> {
    @Override
    public Set<String> excludeModules() {
        return Set.of("com.jwebmp.plugins.themify.icons");
    }

    @Override
    public Set<String> excludeJars() {
        Set<String> jars = new LinkedHashSet<>();
        jars.add("themify-icons.jar");
        for (int digit = 0; digit <= 9; digit++) jars.add("themify-icons-" + digit + "*.jar");
        return jars;
    }
}
