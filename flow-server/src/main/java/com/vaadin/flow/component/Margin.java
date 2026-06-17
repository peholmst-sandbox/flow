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
import java.util.Set;

/**
 * A {@link Modifier} that applies a margin to one or more edges of a component.
 * <p>
 * Use {@link #builder()} to configure the edges and size of the margin. By
 * default the margin is applied to all four edges.
 */
public class Margin extends Modifier {

    private final Set<Edge> edges;
    private final String size;

    /**
     * Creates a new margin with the given edges and size.
     * <p>
     * Prefer {@link #builder()} over calling this constructor directly.
     *
     * @param edges
     *            the edges the margin is applied to, not <code>null</code>
     * @param size
     *            the margin size as a CSS length, not <code>null</code>
     */
    public Margin(Set<Edge> edges, String size) {
        this.edges = Set.copyOf(edges);
        this.size = size;
    }

    /**
     * Creates a new builder for configuring a margin.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * The edges of a component that a margin can be applied to.
     */
    public enum Edge {
        LEFT, TOP, RIGHT, BOTTOM
    }

    /**
     * A builder for configuring and creating {@link Margin} instances.
     */
    public static class Builder {
        private final Set<Edge> edges = EnumSet.noneOf(Edge.class);
        private String size = "var(--lumo-space-m)";

        /**
         * Sets the edges the margin is applied to. If no edges are configured,
         * the margin is applied to all four edges.
         *
         * @param edges
         *            the edges to apply the margin to
         * @return this builder
         */
        public Builder withEdges(Edge... edges) {
            this.edges.addAll(Arrays.asList(edges));
            return this;
        }

        /**
         * Sets the margin size as a CSS length, e.g. {@code "1rem"}. Defaults
         * to {@code "var(--lumo-space-m)"}.
         *
         * @param size
         *            the margin size, not <code>null</code>
         * @return this builder
         */
        public Builder withSize(String size) {
            this.size = size;
            return this;
        }

        /**
         * Sets the margin size as a numeric value with the given unit.
         *
         * @param size
         *            the margin size
         * @param unit
         *            the unit to use, not <code>null</code>
         * @return this builder
         */
        public Builder withSize(float size, Unit unit) {
            this.size = size + unit.toString();
            return this;
        }

        /**
         * Builds the configured margin. If no edges were set, the margin is
         * applied to all four edges.
         *
         * @return the configured margin
         */
        public Margin build() {
            Set<Edge> resolvedEdges = edges.isEmpty()
                    ? EnumSet.allOf(Edge.class)
                    : edges;
            return new Margin(resolvedEdges, size);
        }
    }

    @Override
    protected void applyTo(Component component) {
        if (edges.contains(Edge.LEFT)) {
            component.getStyle().setMarginLeft(size);
        }
        if (edges.contains(Edge.TOP)) {
            component.getStyle().setMarginTop(size);
        }
        if (edges.contains(Edge.RIGHT)) {
            component.getStyle().setMarginRight(size);
        }
        if (edges.contains(Edge.BOTTOM)) {
            component.getStyle().setMarginBottom(size);
        }
    }

    @Override
    protected void removeFrom(Component component) {
        if (edges.contains(Edge.LEFT)) {
            component.getStyle().setMarginLeft(null);
        }
        if (edges.contains(Edge.TOP)) {
            component.getStyle().setMarginTop(null);
        }
        if (edges.contains(Edge.RIGHT)) {
            component.getStyle().setMarginRight(null);
        }
        if (edges.contains(Edge.BOTTOM)) {
            component.getStyle().setMarginBottom(null);
        }
    }
}
