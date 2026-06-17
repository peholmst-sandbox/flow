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

import com.vaadin.flow.dom.Style;

/**
 * A {@link Modifier} that applies a border to one or more edges of a component.
 * <p>
 * For common cases use the static shorthands, e.g. {@link #all()} or
 * {@link #bottom()}, which apply the default themed border. For control over
 * style, weight and color use {@link #builder()}. The same border is applied to
 * every selected edge; for different borders per edge, apply the desired one
 * via {@link Component#addModifier(Modifier)}.
 */
public class Border extends Modifier {

    private final Set<Edge> edges;
    private final BorderStyle style;
    private final Size weight;
    private final String color;

    /**
     * Creates a new border with the given edges, style, weight and color.
     * <p>
     * Prefer the static shorthands or {@link #builder()} over calling this
     * constructor directly.
     *
     * @param edges
     *            the edges the border is applied to, not <code>null</code>
     * @param style
     *            the border style, not <code>null</code>
     * @param weight
     *            the border weight, not <code>null</code>
     * @param color
     *            the border color as a CSS color value, not <code>null</code>
     */
    public Border(Set<Edge> edges, BorderStyle style, Size weight,
            String color) {
        this.edges = EnumSet.copyOf(edges);
        this.style = style;
        this.weight = weight;
        this.color = color;
    }

    /**
     * The available border styles, mapping to the CSS {@code border-style}
     * values.
     */
    public enum BorderStyle {
        DOTTED, DASHED, SOLID, DOUBLE, GROOVE, RIDGE, INSET, OUTSET
    }

    /**
     * Creates a default themed border on all four edges.
     *
     * @return the border
     */
    public static Border all() {
        return builder().build();
    }

    /**
     * Creates a default themed border on the top edge.
     *
     * @return the border
     */
    public static Border top() {
        return builder().withEdges(Edge.TOP).build();
    }

    /**
     * Creates a default themed border on the right edge.
     *
     * @return the border
     */
    public static Border right() {
        return builder().withEdges(Edge.RIGHT).build();
    }

    /**
     * Creates a default themed border on the bottom edge.
     *
     * @return the border
     */
    public static Border bottom() {
        return builder().withEdges(Edge.BOTTOM).build();
    }

    /**
     * Creates a default themed border on the left edge.
     *
     * @return the border
     */
    public static Border left() {
        return builder().withEdges(Edge.LEFT).build();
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
     * A builder for configuring and creating {@link Border} instances.
     */
    public static class Builder {
        private final Set<Edge> edges = EnumSet.noneOf(Edge.class);
        private BorderStyle style = BorderStyle.SOLID;
        private Size weight = Size.pixels(1);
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
         * Sets the border style. Defaults to {@link BorderStyle#SOLID}.
         *
         * @param style
         *            the border style, not <code>null</code>
         * @return this builder
         */
        public Builder withStyle(BorderStyle style) {
            this.style = style;
            return this;
        }

        /**
         * Sets the border weight. Defaults to {@code 1px}.
         *
         * @param weight
         *            the border weight, not <code>null</code>
         * @return this builder
         */
        public Builder withWeight(Size weight) {
            this.weight = weight;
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
        return weight.toCssValue() + " " + style.name().toLowerCase(Locale.ROOT)
                + " " + color;
    }

    private void applyEdge(Style elementStyle, Edge edge, String value) {
        switch (edge) {
        case TOP -> elementStyle.setBorderTop(value);
        case RIGHT -> elementStyle.setBorderRight(value);
        case BOTTOM -> elementStyle.setBorderBottom(value);
        case LEFT -> elementStyle.setBorderLeft(value);
        }
    }

    @Override
    protected void applyTo(Component component) {
        Style elementStyle = component.getStyle();
        String cssShorthand = getCssShorthand();
        edges.forEach(edge -> applyEdge(elementStyle, edge, cssShorthand));
    }

    @Override
    protected void removeFrom(Component component) {
        Style elementStyle = component.getStyle();
        edges.forEach(edge -> applyEdge(elementStyle, edge, null));
    }
}
