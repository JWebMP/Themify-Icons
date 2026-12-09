package com.jwebmp.plugins.themify.icons;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.base.html.DivSimple;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Keeps {@link ThemifyIcons} in step with the {@code @line-ui/themify-icons} release the plugin declares. The fixture
 * {@code themify-icons-classes.txt} lists every glyph class of that package's stylesheet and is produced by
 * {@code src/tools/extract_themify_classes.py}.
 */
class ThemifyIconTest {

    private static final Set<String> classes = new HashSet<>();
    private static String fixturePackage;
    private static String fixtureStylesheet;

    @BeforeAll
    static void loadFixture() {
        try (var in = ThemifyIconTest.class.getResourceAsStream("/themify-icons-classes.txt")) {
            assertNotNull(in, "themify-icons-classes.txt fixture is missing; run src/tools/extract_themify_classes.py");
            for (String line : new String(in.readAllBytes(), StandardCharsets.UTF_8).split("\\R")) {
                if (line.startsWith("# package ")) {
                    fixturePackage = line.substring("# package ".length()).trim();
                } else if (line.startsWith("# stylesheet ")) {
                    fixtureStylesheet = line.substring("# stylesheet ".length()).trim();
                } else if (!line.isBlank() && !line.startsWith("#")) {
                    classes.add(line.trim());
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static String html(ThemifyIcon<?> icon) {
        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(new DivSimple<>().add(icon));
        return page.toString(true);
    }

    @Test
    void fixtureDescribesThePackageAndStylesheetThePluginDeclares() {
        TsDependency dependency = ThemifyIconsPageConfigurator.class.getAnnotation(TsDependency.class);
        NgStyleSheet css = ThemifyIconsPageConfigurator.class.getAnnotation(NgStyleSheet.class);
        assertEquals(dependency.value() + "@" + dependency.version(), fixturePackage.replace(" ", "@"));
        assertEquals("node_modules/" + dependency.value() + "/" + fixtureStylesheet, css.value());
        assertTrue(classes.size() > 300, "fixture should hold the whole stylesheet, found " + classes.size());
    }

    @Test
    void everyConstantRendersAClassThatExistsInTheDeclaredPackage() {
        List<String> missing = new ArrayList<>();
        for (ThemifyIcons icon : ThemifyIcons.values()) {
            if (!classes.contains(icon.toString())) {
                missing.add(icon.name() + " -> " + icon);
            }
        }
        assertTrue(missing.isEmpty(), "constants without a class in " + fixturePackage + ": " + missing);
    }

    @Test
    void everyClassOfThePackageHasAConstantAndConstantsAreUnique() {
        Map<String, ThemifyIcons> rendered = new HashMap<>();
        for (ThemifyIcons icon : ThemifyIcons.values()) {
            ThemifyIcons other = rendered.put(icon.toString(), icon);
            assertNull(other, icon + " is rendered by both " + other + " and " + icon.name());
        }
        Set<String> uncovered = new HashSet<>(classes);
        uncovered.removeAll(rendered.keySet());
        assertTrue(uncovered.isEmpty(), "icons without a constant: " + uncovered);
    }

    @Test
    void namesBecomeLowerCaseDashedClassesAndKeywordEscapesAreDropped() {
        assertEquals("ti-angle-double-down", ThemifyIcons.angle_double_down.toString());
        assertEquals("ti-Italic", ThemifyIcons.Italic.toString(), "the stylesheet defines this one class with a capital");
        assertEquals("ti-import", ThemifyIcons.$import.toString());
        assertEquals("ti-package", ThemifyIcons.$package.toString());
        assertEquals("ti-window", ThemifyIcons.window.toString());
        for (ThemifyIcons icon : ThemifyIcons.values()) {
            assertTrue(icon.toString().matches("ti-[A-Za-z0-9]+(-[a-z0-9]+)*"), icon.name() + " -> " + icon);
        }
    }

    @Test
    void anIconRendersItsClassThroughAPageAndChangingItReplacesTheClass() {
        ThemifyIcon<?> icon = new ThemifyIcon<>(ThemifyIcons.angle_double_down);
        String html = html(icon);
        assertTrue(html.contains("<span"), html);
        assertTrue(html.contains("ti-angle-double-down"), html);

        assertSame(icon, icon.setIcon(ThemifyIcons.home));
        assertEquals(ThemifyIcons.home, icon.getIcon());
        assertEquals("ti-home", icon.getClassName());
        assertTrue(icon.getClasses().contains("ti-home"));
        assertFalse(icon.getClasses().contains("ti-angle-double-down"));
        assertSame(icon, icon.getIconComponent());
    }

    @Test
    void anIconWithoutAnIconRendersWithoutFailingAndNullClearsTheClass() {
        ThemifyIcon<?> icon = new ThemifyIcon<>();
        assertNull(icon.getIcon());
        assertEquals("", icon.getClassName());
        assertDoesNotThrow(() -> html(icon));
        assertTrue(icon.getClasses().stream().noneMatch(c -> c.startsWith("ti-")));

        icon.setIcon(ThemifyIcons.user).setIcon(null);
        assertTrue(icon.getClasses().stream().noneMatch(c -> c.startsWith("ti-")));
    }
}
