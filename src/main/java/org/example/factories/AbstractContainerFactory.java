package org.example.factories;

import org.example.containers.EmptyableContainer;

public interface AbstractContainerFactory {
    EmptyableContainer createContainer(int capacity);
}
