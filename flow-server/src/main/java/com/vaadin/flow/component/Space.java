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

/**
 * A semantic spacing scale that maps to the Vaadin design system spacing
 * tokens, so that common spacing can be expressed without referring to concrete
 * CSS lengths or custom property names.
 * <p>
 * The scale resolves to different token families depending on context: padding
 * resolves to the {@code --vaadin-padding-*} tokens, while margins resolve to
 * the {@code --vaadin-gap-*} tokens. Both are part of the theme-neutral base
 * styles and therefore adapt to the active theme.
 * <p>
 * For values outside this scale, the modifier builders accept a {@link Size}
 * instead.
 */
public enum Space {

    /**
     * No spacing, resolves to {@code "0"}.
     */
    NONE(null),

    /**
     * Extra-small spacing, e.g. {@code --vaadin-padding-xs}.
     */
    XSMALL("xs"),

    /**
     * Small spacing, e.g. {@code --vaadin-padding-s}.
     */
    SMALL("s"),

    /**
     * Medium spacing, e.g. {@code --vaadin-padding-m}.
     */
    MEDIUM("m"),

    /**
     * Large spacing, e.g. {@code --vaadin-padding-l}.
     */
    LARGE("l"),

    /**
     * Extra-large spacing, e.g. {@code --vaadin-padding-xl}.
     */
    XLARGE("xl");

    private final String suffix;

    Space(String suffix) {
        this.suffix = suffix;
    }

    /**
     * Resolves this scale value to a padding {@link Size}.
     *
     * @return the corresponding padding size
     */
    Size asPadding() {
        return token("padding");
    }

    /**
     * Resolves this scale value to a gap {@link Size}, used for margins.
     *
     * @return the corresponding gap size
     */
    Size asGap() {
        return token("gap");
    }

    private Size token(String name) {
        return suffix == null ? Size.NONE
                : Size.ofCssValue("var(--vaadin-" + name + "-" + suffix + ")");
    }
}
