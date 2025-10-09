package org.example.factories;

import org.example.containers.EmptyableContainer;
import org.example.containers.LeakyBucket;

public class LeakyBucketFactory implements AbstractContainerFactory {

    @Override
    public EmptyableContainer createContainer(int capacity) {
        return new LeakyBucket(capacity);
    }
}
