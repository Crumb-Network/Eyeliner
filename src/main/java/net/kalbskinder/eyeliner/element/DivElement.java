package net.kalbskinder.eyeliner.element;

import net.kalbskinder.eyeliner.style.Style;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * A plain container for grouping elements, e.g. {@code <div direction="row">} to place buttons next to each other.
 * It has no behavior of its own; it only lays out its children and can have a background and border.
 */
public final class DivElement extends Element {

    public DivElement(@Nullable String id, Style style, List<Element> children) {
        super("div", id, style, children);
    }
}
