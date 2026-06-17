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

import java.util.EnumMap;
import java.util.Map;

import com.vaadin.flow.dom.Style;

/**
 * A {@link Modifier} that applies a margin to one or more edges of a component.
 * <p>
 * For common cases use the static shorthands with the semantic {@link Space}
 * scale, e.g. {@code Margin.all(Space.MEDIUM)} or
 * {@code Margin.horizontal(Space.LARGE)}. For fine-grained control, including a
 * different size per edge, use {@link #builder()} with {@link Size} values.
 */
public class Margin extends Modifier {

    private final Map<Edge, Size> sizes;

    /**
     * Creates a new margin from a map of edges to sizes.
     * <p>
     * Prefer the static shorthands or {@link #builder()} over calling this
     * constructor directly.
     *
     * @param sizes
     *            the size to apply per edge, not <code>null</code>
     */
    public Margin(Map<Edge, Size> sizes) {
        this.sizes = new EnumMap<>(sizes);
    }

    /**
     * Creates a margin applied equally to all four edges.
     *
     * @param space
     *            the spacing scale value
     * @return the margin
     */
    public static Margin all(Space space) {
        return all(space.asGap());
    }

    /**
     * Creates a margin applied equally to all four edges.
     *
     * @param size
     *            the margin size
     * @return the margin
     */
    public static Margin all(Size size) {
        return builder().withAll(size).build();
    }

    /**
     * Creates a zero margin on all four edges, e.g. to remove a margin
     * inherited from a theme.
     *
     * @return the margin
     */
    public static Margin none() {
        return all(Size.NONE);
    }

    /**
     * Creates a margin applied to the left and right edges.
     *
     * @param space
     *            the spacing scale value
     * @return the margin
     */
    public static Margin horizontal(Space space) {
        return horizontal(space.asGap());
    }

    /**
     * Creates a margin applied to the left and right edges.
     *
     * @param size
     *            the margin size
     * @return the margin
     */
    public static Margin horizontal(Size size) {
        return builder().withHorizontal(size).build();
    }

    /**
     * Creates a margin applied to the top and bottom edges.
     *
     * @param space
     *            the spacing scale value
     * @return the margin
     */
    public static Margin vertical(Space space) {
        return vertical(space.asGap());
    }

    /**
     * Creates a margin applied to the top and bottom edges.
     *
     * @param size
     *            the margin size
     * @return the margin
     */
    public static Margin vertical(Size size) {
        return builder().withVertical(size).build();
    }

    /**
     * Creates a margin with separate vertical (top and bottom) and horizontal
     * (left and right) sizes.
     *
     * @param vertical
     *            the spacing for the top and bottom edges
     * @param horizontal
     *            the spacing for the left and right edges
     * @return the margin
     */
    public static Margin symmetric(Space vertical, Space horizontal) {
        return builder().withVertical(vertical.asGap())
                .withHorizontal(horizontal.asGap()).build();
    }

    /**
     * Creates a new builder for configuring a margin per edge.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder for configuring and creating {@link Margin} instances with a
     * size per edge.
     */
    public static class Builder {
        private final Map<Edge, Size> sizes = new EnumMap<>(Edge.class);

        /**
         * Sets the same size on all four edges.
         *
         * @param size
         *            the margin size
         * @return this builder
         */
        public Builder withAll(Size size) {
            for (Edge edge : Edge.values()) {
                sizes.put(edge, size);
            }
            return this;
        }

        /**
         * Sets the same size on the left and right edges.
         *
         * @param size
         *            the margin size
         * @return this builder
         */
        public Builder withHorizontal(Size size) {
            sizes.put(Edge.LEFT, size);
            sizes.put(Edge.RIGHT, size);
            return this;
        }

        /**
         * Sets the same size on the top and bottom edges.
         *
         * @param size
         *            the margin size
         * @return this builder
         */
        public Builder withVertical(Size size) {
            sizes.put(Edge.TOP, size);
            sizes.put(Edge.BOTTOM, size);
            return this;
        }

        /**
         * Sets the margin size for the top edge.
         *
         * @param size
         *            the margin size
         * @return this builder
         */
        public Builder withTop(Size size) {
            sizes.put(Edge.TOP, size);
            return this;
        }

        /**
         * Sets the margin size for the right edge.
         *
         * @param size
         *            the margin size
         * @return this builder
         */
        public Builder withRight(Size size) {
            sizes.put(Edge.RIGHT, size);
            return this;
        }

        /**
         * Sets the margin size for the bottom edge.
         *
         * @param size
         *            the margin size
         * @return this builder
         */
        public Builder withBottom(Size size) {
            sizes.put(Edge.BOTTOM, size);
            return this;
        }

        /**
         * Sets the margin size for the left edge.
         *
         * @param size
         *            the margin size
         * @return this builder
         */
        public Builder withLeft(Size size) {
            sizes.put(Edge.LEFT, size);
            return this;
        }

        /**
         * Builds the configured margin.
         *
         * @return the configured margin
         */
        public Margin build() {
            return new Margin(sizes);
        }
    }

    private static void applyEdge(Style style, Edge edge, String value) {
        switch (edge) {
        case TOP -> style.setMarginTop(value);
        case RIGHT -> style.setMarginRight(value);
        case BOTTOM -> style.setMarginBottom(value);
        case LEFT -> style.setMarginLeft(value);
        }
    }

    @Override
    protected void applyTo(Component component) {
        Style style = component.getStyle();
        sizes.forEach(
                (edge, size) -> applyEdge(style, edge, size.toCssValue()));
    }

    @Override
    protected void removeFrom(Component component) {
        Style style = component.getStyle();
        sizes.keySet().forEach(edge -> applyEdge(style, edge, null));
    }
}
