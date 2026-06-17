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

import java.util.Arrays;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Set;

/**
 * A {@link Modifier} that applies a border to one or more edges of a component.
 * <p>
 * Use {@link #builder()} to configure the edges, style, weight and color of the
 * border. By default the border is applied to all four edges.
 */
public class Border extends Modifier {

    private final Set<Edge> edges;
    private final Style style;
    private final String weight;
    private final String color;

    /**
     * Creates a new border with the given edges, style, weight and color.
     * <p>
     * Prefer {@link #builder()} over calling this constructor directly.
     *
     * @param edges
     *            the edges the border is applied to, not <code>null</code>
     * @param style
     *            the border style, not <code>null</code>
     * @param weight
     *            the border weight as a CSS length, not <code>null</code>
     * @param color
     *            the border color as a CSS color value, not <code>null</code>
     */
    public Border(Set<Edge> edges, Style style, String weight, String color) {
        this.edges = Set.copyOf(edges);
        this.style = style;
        this.weight = weight;
        this.color = color;
    }

    /**
     * Creates a new builder for configuring a border.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * The edges of a component that a border can be applied to.
     */
    public enum Edge {
        LEFT, TOP, RIGHT, BOTTOM
    }

    /**
     * The available border styles, mapping to the CSS {@code border-style}
     * values.
     */
    public enum Style {
        DOTTED, DASHED, SOLID, DOUBLE, GROOVE, RIDGE, INSET, OUTSET
    }

    /**
     * A builder for configuring and creating {@link Border} instances.
     */
    public static class Builder {
        private final Set<Edge> edges = EnumSet.noneOf(Edge.class);
        private Style style = Style.SOLID;
        private String weight = "1px";
        private String color = "var(--vaadin-border-color)";

        /**
         * Sets the edges the border is applied to. If no edges are configured,
         * the border is applied to all four edges.
         *
         * @param edges
         *            the edges to apply the border to
         * @return this builder
         */
        public Builder withEdges(Edge... edges) {
            this.edges.addAll(Arrays.asList(edges));
            return this;
        }

        /**
         * Sets the border style. Defaults to {@link Style#SOLID}.
         *
         * @param style
         *            the border style, not <code>null</code>
         * @return this builder
         */
        public Builder withStyle(Style style) {
            this.style = style;
            return this;
        }

        /**
         * Sets the border weight as a CSS length, e.g. {@code "2px"}. Defaults
         * to {@code "1px"}.
         *
         * @param weight
         *            the border weight, not <code>null</code>
         * @return this builder
         */
        public Builder withWeight(String weight) {
            this.weight = weight;
            return this;
        }

        /**
         * Sets the border weight as a numeric value with the given unit.
         *
         * @param weight
         *            the border weight
         * @param unit
         *            the unit to use, not <code>null</code>
         * @return this builder
         */
        public Builder withWeight(float weight, Unit unit) {
            this.weight = weight + unit.toString();
            return this;
        }

        /**
         * Sets the border color as a CSS color value. Defaults to
         * {@code "var(--vaadin-border-color)"}.
         *
         * @param color
         *            the border color, not <code>null</code>
         * @return this builder
         */
        public Builder withColor(String color) {
            this.color = color;
            return this;
        }

        /**
         * Builds the configured border. If no edges were set, the border is
         * applied to all four edges.
         *
         * @return the configured border
         */
        public Border build() {
            Set<Edge> resolvedEdges = edges.isEmpty()
                    ? EnumSet.allOf(Edge.class)
                    : edges;
            return new Border(resolvedEdges, style, weight, color);
        }
    }

    private String getCssShorthand() {
        return weight + " " + style.name().toLowerCase(Locale.ROOT) + " "
                + color;
    }

    @Override
    protected void applyTo(Component component) {
        var cssShorthand = getCssShorthand();
        if (edges.contains(Edge.LEFT)) {
            component.getStyle().setBorderLeft(cssShorthand);
        }
        if (edges.contains(Edge.TOP)) {
            component.getStyle().setBorderTop(cssShorthand);
        }
        if (edges.contains(Edge.RIGHT)) {
            component.getStyle().setBorderRight(cssShorthand);
        }
        if (edges.contains(Edge.BOTTOM)) {
            component.getStyle().setBorderBottom(cssShorthand);
        }
    }

    @Override
    protected void removeFrom(Component component) {
        if (edges.contains(Edge.LEFT)) {
            component.getStyle().setBorderLeft(null);
        }
        if (edges.contains(Edge.TOP)) {
            component.getStyle().setBorderTop(null);
        }
        if (edges.contains(Edge.RIGHT)) {
            component.getStyle().setBorderRight(null);
        }
        if (edges.contains(Edge.BOTTOM)) {
            component.getStyle().setBorderBottom(null);
        }
    }
}
