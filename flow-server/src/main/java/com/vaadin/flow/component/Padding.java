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
 * A {@link Modifier} that applies padding to one or more edges of a component.
 * <p>
 * For common cases use the static shorthands with the semantic {@link Space}
 * scale, e.g. {@code Padding.all(Space.MEDIUM)} or
 * {@code Padding.horizontal(Space.LARGE)}. For fine-grained control, including
 * a different size per edge, use {@link #builder()} with {@link Size} values.
 */
public class Padding extends Modifier {

    private final Map<Edge, Size> sizes;

    /**
     * Creates a new padding from a map of edges to sizes.
     * <p>
     * Prefer the static shorthands or {@link #builder()} over calling this
     * constructor directly.
     *
     * @param sizes
     *            the size to apply per edge, not <code>null</code>
     */
    public Padding(Map<Edge, Size> sizes) {
        this.sizes = new EnumMap<>(sizes);
    }

    /**
     * Creates padding applied equally to all four edges.
     *
     * @param space
     *            the spacing scale value
     * @return the padding
     */
    public static Padding all(Space space) {
        return all(space.asPadding());
    }

    /**
     * Creates padding applied equally to all four edges.
     *
     * @param size
     *            the padding size
     * @return the padding
     */
    public static Padding all(Size size) {
        return builder().withAll(size).build();
    }

    /**
     * Creates zero padding on all four edges, e.g. to remove padding inherited
     * from a theme.
     *
     * @return the padding
     */
    public static Padding none() {
        return all(Size.NONE);
    }

    /**
     * Creates padding applied to the left and right edges.
     *
     * @param space
     *            the spacing scale value
     * @return the padding
     */
    public static Padding horizontal(Space space) {
        return horizontal(space.asPadding());
    }

    /**
     * Creates padding applied to the left and right edges.
     *
     * @param size
     *            the padding size
     * @return the padding
     */
    public static Padding horizontal(Size size) {
        return builder().withHorizontal(size).build();
    }

    /**
     * Creates padding applied to the top and bottom edges.
     *
     * @param space
     *            the spacing scale value
     * @return the padding
     */
    public static Padding vertical(Space space) {
        return vertical(space.asPadding());
    }

    /**
     * Creates padding applied to the top and bottom edges.
     *
     * @param size
     *            the padding size
     * @return the padding
     */
    public static Padding vertical(Size size) {
        return builder().withVertical(size).build();
    }

    /**
     * Creates padding with separate vertical (top and bottom) and horizontal
     * (left and right) sizes.
     *
     * @param vertical
     *            the spacing for the top and bottom edges
     * @param horizontal
     *            the spacing for the left and right edges
     * @return the padding
     */
    public static Padding symmetric(Space vertical, Space horizontal) {
        return builder().withVertical(vertical.asPadding())
                .withHorizontal(horizontal.asPadding()).build();
    }

    /**
     * Creates a new builder for configuring padding per edge.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder for configuring and creating {@link Padding} instances with a
     * size per edge.
     */
    public static class Builder {
        private final Map<Edge, Size> sizes = new EnumMap<>(Edge.class);

        /**
         * Sets the same size on all four edges.
         *
         * @param size
         *            the padding size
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
         *            the padding size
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
         *            the padding size
         * @return this builder
         */
        public Builder withVertical(Size size) {
            sizes.put(Edge.TOP, size);
            sizes.put(Edge.BOTTOM, size);
            return this;
        }

        /**
         * Sets the padding size for the top edge.
         *
         * @param size
         *            the padding size
         * @return this builder
         */
        public Builder withTop(Size size) {
            sizes.put(Edge.TOP, size);
            return this;
        }

        /**
         * Sets the padding size for the right edge.
         *
         * @param size
         *            the padding size
         * @return this builder
         */
        public Builder withRight(Size size) {
            sizes.put(Edge.RIGHT, size);
            return this;
        }

        /**
         * Sets the padding size for the bottom edge.
         *
         * @param size
         *            the padding size
         * @return this builder
         */
        public Builder withBottom(Size size) {
            sizes.put(Edge.BOTTOM, size);
            return this;
        }

        /**
         * Sets the padding size for the left edge.
         *
         * @param size
         *            the padding size
         * @return this builder
         */
        public Builder withLeft(Size size) {
            sizes.put(Edge.LEFT, size);
            return this;
        }

        /**
         * Builds the configured padding.
         *
         * @return the configured padding
         */
        public Padding build() {
            return new Padding(sizes);
        }
    }

    private static void applyEdge(Style style, Edge edge, String value) {
        switch (edge) {
        case TOP -> style.setPaddingTop(value);
        case RIGHT -> style.setPaddingRight(value);
        case BOTTOM -> style.setPaddingBottom(value);
        case LEFT -> style.setPaddingLeft(value);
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
