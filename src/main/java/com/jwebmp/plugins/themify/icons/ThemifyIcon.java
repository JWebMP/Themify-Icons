package com.jwebmp.plugins.themify.icons;

import com.jwebmp.core.base.html.Span;
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.base.interfaces.IIcon;

/**
 * A Themify icon: a {@code span} element (<a href="https://html.spec.whatwg.org/multipage/text-level-semantics.html#the-span-element">WHATWG
 * HTML, the span element</a>) carrying the {@code ti-} class of the chosen {@link ThemifyIcons} constant, which the
 * <a href="https://themify.me/themify-icons">Themify Icons</a> stylesheet turns into a glyph.
 *
 * @param <J>
 * 		Always this type
 */
public class ThemifyIcon<J extends ThemifyIcon<J>> extends Span<IComponentHierarchyBase<?, ?>, NoAttributes, J>
        implements IIcon<com.jwebmp.core.base.interfaces.IComponentHierarchyBase<?, ?>, J> {
    private ThemifyIcons icon;

    /**
     * Creates a span showing the given icon.
     *
     * @param icon
     * 		The icon to show
     */
    public ThemifyIcon(ThemifyIcons icon) {
        setIcon(icon);
    }

    /**
     * Creates a span with no icon selected; choose one with {@link #setIcon(ThemifyIcons)}.
     */
    public ThemifyIcon() {
        // No config required
    }

    /**
     * Returns the selected icon.
     *
     * @return The icon, null when none has been chosen
     */
    public ThemifyIcons getIcon() {
        return icon;
    }

    /**
     * Sets the icon, replacing the class of a previously selected one. Passing null removes the icon class.
     *
     * @param icon
     * 		The icon, or null to clear it
     *
     * @return Always this object
     */
    @SuppressWarnings("unchecked")
    public J setIcon(ThemifyIcons icon) {
        if (this.icon != null) {
            getClasses().remove(this.icon.toString());
        }
        this.icon = icon;
        if (icon != null) {
            addClass(icon);
        }
        return (J) this;
    }

    /**
     * The CSS class of the selected icon.
     *
     * @return the icon's {@code ti-} class, or an empty string when no icon is selected
     */
    @Override
    public String getClassName() {
        return icon == null ? "" : icon.toString();
    }

    /**
     * The component that renders the icon, which is this element.
     *
     * @return this
     */
    @Override
    public IComponentHierarchyBase<?, ?> getIconComponent() {
        return this;
    }
}
