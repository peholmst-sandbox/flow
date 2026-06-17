package com.vaadin.flow.component;

import java.io.Serializable;

public abstract class Modifier implements Serializable {

    protected abstract void applyTo(Component component);

    protected abstract void removeFrom(Component component);

}
