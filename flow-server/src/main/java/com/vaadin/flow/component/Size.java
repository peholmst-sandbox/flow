/*
 * Copyright 2000-2026 Vaadin Ltd.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 */
package com.vaadin.flow.component;

import java.io.Serializable;
import java.util.Objects;

/**
 * An immutable CSS length value used by {@link Modifier modifiers} to express
 * concrete sizes such as a margin, padding or border weight.
 * <p>
 * Use the factory methods for common units, e.g. {@link #pixels(float)} or
 * {@link #rem(float)}, {@link #of(float, Unit)} for an arbitrary {@link Unit},
 * or {@link #ofCssValue(String)} as an escape hatch for any raw CSS length,
 * including custom properties such as {@code "var(--my-size)"}.
 */
public final class Size implements Serializable {

    /**
     * A zero-length size, rendered as {@code "0"}.
     */
    public static final Size NONE = new Size("0");

    private final String cssValue;

    private Size(String cssValue) {
        this.cssValue = cssValue;
    }

    /**
     * Creates a size in pixels (the CSS {@code px} unit).
     *
     * @param value
     *            the number of pixels
     * @return a new size
     */
    public static Size pixels(float value) {
        return new Size(format(value) + "px");
    }

    /**
     * Creates a size in the CSS {@code rem} unit, relative to the root font
     * size.
     *
     * @param value
     *            the number of rems
     * @return a new size
     */
    public static Size rem(float value) {
        return new Size(format(value) + "rem");
    }

    /**
     * Creates a size with the given numeric value and {@link Unit}.
     *
     * @param value
     *            the numeric value
     * @param unit
     *            the unit to use, not <code>null</code>
     * @return a new size
     */
    public static Size of(float value, Unit unit) {
        return new Size(format(value) + unit);
    }

    /**
     * Creates a size from a raw CSS length value. This is the escape hatch for
     * values that the typed factory methods do not cover, such as
     * {@code "max(1rem, 2vw)"} or a custom property like
     * {@code "var(--my-size)"}.
     *
     * @param cssValue
     *            the raw CSS value, not <code>null</code>
     * @return a new size
     */
    public static Size ofCssValue(String cssValue) {
        return new Size(Objects.requireNonNull(cssValue));
    }

    /**
     * Gets this size as a CSS value string.
     *
     * @return the CSS value
     */
    public String toCssValue() {
        return cssValue;
    }

    private static String format(float value) {
        if (value == Math.rint(value) && !Float.isInfinite(value)) {
            return Integer.toString((int) value);
        }
        return Float.toString(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Size other && cssValue.equals(other.cssValue);
    }

    @Override
    public int hashCode() {
        return cssValue.hashCode();
    }

    @Override
    public String toString() {
        return cssValue;
    }
}
