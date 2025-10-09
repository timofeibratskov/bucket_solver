package org.example.factories;

import org.example.containers.Bucket;
import org.example.containers.EmptyableContainer;

public class BucketFactory implements AbstractContainerFactory {

    @Override
    public EmptyableContainer createContainer(int capacity) {
        return new Bucket(capacity);
    }
}
