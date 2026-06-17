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
 */
public class BoxShadow extends Modifier {

    private final String offsetX;
    private final String offsetY;
    private final String blur;
    private final String spread;
    private final String color;
    private final boolean inset;

    /**
     * Creates a new box shadow with the given values.
     * <p>
     * Prefer {@link #builder()} over calling this constructor directly.
     *
     * @param offsetX
     *            the horizontal offset as a CSS length, not <code>null</code>
     * @param offsetY
     *            the vertical offset as a CSS length, not <code>null</code>
     * @param blur
     *            the blur radius as a CSS length, not <code>null</code>
     * @param spread
     *            the spread radius as a CSS length, not <code>null</code>
     * @param color
     *            the shadow color as a CSS color value, not <code>null</code>
     * @param inset
     *            <code>true</code> to render the shadow inside the component
     */
    public BoxShadow(String offsetX, String offsetY, String blur, String spread,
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
        private String offsetX = "0";
        private String offsetY = "4px";
        private String blur = "8px";
        private String spread = "0";
        private String color = "rgba(0, 0, 0, 0.15)";
        private boolean inset = false;

        /**
         * Sets the horizontal offset of the shadow as a CSS length. Defaults to
         * {@code "0"}.
         *
         * @param offsetX
         *            the horizontal offset, not <code>null</code>
         * @return this builder
         */
        public Builder withOffsetX(String offsetX) {
            this.offsetX = offsetX;
            return this;
        }

        /**
         * Sets the vertical offset of the shadow as a CSS length. Defaults to
         * {@code "4px"}.
         *
         * @param offsetY
         *            the vertical offset, not <code>null</code>
         * @return this builder
         */
        public Builder withOffsetY(String offsetY) {
            this.offsetY = offsetY;
            return this;
        }

        /**
         * Sets the offset of the shadow as numeric values with the given unit.
         *
         * @param offsetX
         *            the horizontal offset
         * @param offsetY
         *            the vertical offset
         * @param unit
         *            the unit to use, not <code>null</code>
         * @return this builder
         */
        public Builder withOffset(float offsetX, float offsetY, Unit unit) {
            this.offsetX = offsetX + unit.toString();
            this.offsetY = offsetY + unit.toString();
            return this;
        }

        /**
         * Sets the blur radius of the shadow as a CSS length. Defaults to
         * {@code "8px"}.
         *
         * @param blur
         *            the blur radius, not <code>null</code>
         * @return this builder
         */
        public Builder withBlur(String blur) {
            this.blur = blur;
            return this;
        }

        /**
         * Sets the blur radius of the shadow as a numeric value with the given
         * unit.
         *
         * @param blur
         *            the blur radius
         * @param unit
         *            the unit to use, not <code>null</code>
         * @return this builder
         */
        public Builder withBlur(float blur, Unit unit) {
            this.blur = blur + unit.toString();
            return this;
        }

        /**
         * Sets the spread radius of the shadow as a CSS length. Defaults to
         * {@code "0"}.
         *
         * @param spread
         *            the spread radius, not <code>null</code>
         * @return this builder
         */
        public Builder withSpread(String spread) {
            this.spread = spread;
            return this;
        }

        /**
         * Sets the spread radius of the shadow as a numeric value with the
         * given unit.
         *
         * @param spread
         *            the spread radius
         * @param unit
         *            the unit to use, not <code>null</code>
         * @return this builder
         */
        public Builder withSpread(float spread, Unit unit) {
            this.spread = spread + unit.toString();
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
        return prefix + offsetX + " " + offsetY + " " + blur + " " + spread
                + " " + color;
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
