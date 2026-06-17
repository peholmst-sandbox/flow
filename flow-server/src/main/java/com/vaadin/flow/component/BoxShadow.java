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
 * A {@link Modifier} that applies a box shadow to a component.
 * <p>
 * Use {@link #builder()} to configure the offset, blur, spread, color and inset
 * of the shadow. The configured values are combined into a single CSS
 * {@code box-shadow} value.
 * <p>
 * Unlike spacing, the Vaadin base styles do not define a theme-neutral shadow
 * token, so this modifier does not yet offer a semantic elevation scale; the
 * values are expressed directly with {@link Size} and a CSS color.
 */
public class BoxShadow extends Modifier {

    private final Size offsetX;
    private final Size offsetY;
    private final Size blur;
    private final Size spread;
    private final String color;
    private final boolean inset;

    /**
     * Creates a new box shadow with the given values.
     * <p>
     * Prefer {@link #builder()} over calling this constructor directly.
     *
     * @param offsetX
     *            the horizontal offset, not <code>null</code>
     * @param offsetY
     *            the vertical offset, not <code>null</code>
     * @param blur
     *            the blur radius, not <code>null</code>
     * @param spread
     *            the spread radius, not <code>null</code>
     * @param color
     *            the shadow color as a CSS color value, not <code>null</code>
     * @param inset
     *            <code>true</code> to render the shadow inside the component
     */
    public BoxShadow(Size offsetX, Size offsetY, Size blur, Size spread,
            String color, boolean inset) {
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.blur = blur;
        this.spread = spread;
        this.color = color;
        this.inset = inset;
    }

    /**
     * Creates a new builder for configuring a box shadow.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder for configuring and creating {@link BoxShadow} instances.
     */
    public static class Builder {
        private Size offsetX = Size.NONE;
        private Size offsetY = Size.pixels(4);
        private Size blur = Size.pixels(8);
        private Size spread = Size.NONE;
        private String color = "rgba(0, 0, 0, 0.15)";
        private boolean inset = false;

        /**
         * Sets the horizontal offset of the shadow. Defaults to zero.
         *
         * @param offsetX
         *            the horizontal offset, not <code>null</code>
         * @return this builder
         */
        public Builder withOffsetX(Size offsetX) {
            this.offsetX = offsetX;
            return this;
        }

        /**
         * Sets the vertical offset of the shadow. Defaults to {@code 4px}.
         *
         * @param offsetY
         *            the vertical offset, not <code>null</code>
         * @return this builder
         */
        public Builder withOffsetY(Size offsetY) {
            this.offsetY = offsetY;
            return this;
        }

        /**
         * Sets both offsets of the shadow.
         *
         * @param offsetX
         *            the horizontal offset, not <code>null</code>
         * @param offsetY
         *            the vertical offset, not <code>null</code>
         * @return this builder
         */
        public Builder withOffset(Size offsetX, Size offsetY) {
            this.offsetX = offsetX;
            this.offsetY = offsetY;
            return this;
        }

        /**
         * Sets the blur radius of the shadow. Defaults to {@code 8px}.
         *
         * @param blur
         *            the blur radius, not <code>null</code>
         * @return this builder
         */
        public Builder withBlur(Size blur) {
            this.blur = blur;
            return this;
        }

        /**
         * Sets the spread radius of the shadow. Defaults to zero.
         *
         * @param spread
         *            the spread radius, not <code>null</code>
         * @return this builder
         */
        public Builder withSpread(Size spread) {
            this.spread = spread;
            return this;
        }

        /**
         * Sets the shadow color as a CSS color value. Defaults to
         * {@code "rgba(0, 0, 0, 0.15)"}.
         *
         * @param color
         *            the shadow color, not <code>null</code>
         * @return this builder
         */
        public Builder withColor(String color) {
            this.color = color;
            return this;
        }

        /**
         * Sets whether the shadow is rendered inside the component. Defaults to
         * {@code false}.
         *
         * @param inset
         *            <code>true</code> to render the shadow inside the
         *            component
         * @return this builder
         */
        public Builder withInset(boolean inset) {
            this.inset = inset;
            return this;
        }

        /**
         * Builds the configured box shadow.
         *
         * @return the configured box shadow
         */
        public BoxShadow build() {
            return new BoxShadow(offsetX, offsetY, blur, spread, color, inset);
        }
    }

    private String getCssShorthand() {
        var prefix = inset ? "inset " : "";
        return prefix + offsetX.toCssValue() + " " + offsetY.toCssValue() + " "
                + blur.toCssValue() + " " + spread.toCssValue() + " " + color;
    }

    @Override
    protected void applyTo(Component component) {
        component.getStyle().setBoxShadow(getCssShorthand());
    }

    @Override
    protected void removeFrom(Component component) {
        component.getStyle().setBoxShadow(null);
    }
}
