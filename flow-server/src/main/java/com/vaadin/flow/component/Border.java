package com.vaadin.flow.component;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Border extends Modifier {

    private final Set<Edge> edges;
    private final Style style;
    private final String weight;
    private final String color;

    public Border(Set<Edge> edges, Style style, String weight, String color) {
        this.edges = Set.copyOf(edges);
        this.style = style;
        this.weight = weight;
        this.color = color;
    }

    public static Builder builder() {
        return new Builder();
    }

    public enum Edge {
        LEFT, TOP, RIGHT, BOTTOM
    }

    public enum Style {
        DOTTED, DASHED, SOLID, DOUBLE, GROOVE, RIDGE, INSET, OUTSET
    }

    public static class Builder {
        private final Set<Edge> edges = new HashSet<>();
        private Style style = Style.SOLID;
        private String weight = "1px";
        private String color = "var(--vaadin-border-color)";

        public Builder withEdges(Edge... edges) {
            this.edges.addAll(Arrays.asList(edges));
            return this;
        }

        public Builder withStyle(Style style) {
            this.style = style;
            return this;
        }

        public Builder withWeight(String weight) {
            this.weight = weight;
            return this;
        }

        public Builder withWeight(float weight, Unit unit) {
            this.weight = weight + unit.toString();
            return this;
        }

        public Builder withColor(String color) {
            this.color = color;
            return this;
        }

        public Border build() {
            if (edges.isEmpty()) {
                edges.add(Edge.LEFT);
                edges.add(Edge.TOP);
                edges.add(Edge.RIGHT);
                edges.add(Edge.BOTTOM);
            }
            return new Border(edges, style, weight, color);
        }
    }

    private String getCssShorthand() {
        return weight + " " + style.name().toLowerCase() + " " + color;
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
