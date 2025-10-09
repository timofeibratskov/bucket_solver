package org.example.factories;

public class ContainerFactoryProvider {

    private ContainerFactoryProvider() {}

    public static AbstractContainerFactory getFactory(int choice) {

        return switch (choice) {
            case 1 -> new BucketFactory();
            case 2 -> new LeakyBucketFactory();
            case 3 -> new PotFactory();
            case 4 -> new FlaskFactory();
            default -> throw new IllegalArgumentException("Неверный тип контейнера");
        };
    }
}
