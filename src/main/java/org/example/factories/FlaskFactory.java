package org.example.factories;

import org.example.containers.EmptyableContainer;
import org.example.containers.Flask;

public class FlaskFactory implements AbstractContainerFactory {
    @Override
    public EmptyableContainer createContainer(int capacity) {
        return new Flask(capacity);
    }
}
