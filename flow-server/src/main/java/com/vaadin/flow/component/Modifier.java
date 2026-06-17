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

import java.io.Serializable;

/**
 * A reusable, declarative unit of styling or behavior that can be applied to
 * and removed from a {@link Component}.
 * <p>
 * At most one modifier of any given type can be applied to a component at a
 * time. See {@link Component#addModifier(Modifier)},
 * {@link Component#setModifiers(Modifier...)} and
 * {@link Component#removeModifier(Class)}.
 * <p>
 * Implementations must ensure that {@link #removeFrom(Component)} reverts
 * exactly what {@link #applyTo(Component)} changed, so that applying and later
 * removing the modifier leaves the component in its original state.
 */
public abstract class Modifier implements Serializable {

    /**
     * Applies this modifier to the given component.
     *
     * @param component
     *            the component to apply this modifier to, not <code>null</code>
     */
    protected abstract void applyTo(Component component);

    /**
     * Removes the effect of this modifier from the given component, reverting
     * the changes made by {@link #applyTo(Component)}.
     *
     * @param component
     *            the component to remove this modifier from, not
     *            <code>null</code>
     */
    protected abstract void removeFrom(Component component);

}
