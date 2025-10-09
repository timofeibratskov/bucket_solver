package org.example.factories;

import org.example.containers.EmptyableContainer;
import org.example.containers.Pot;

public class PotFactory implements AbstractContainerFactory {
    @Override
    public EmptyableContainer createContainer(int capacity) {
        return new Pot(capacity);
    }
}
