package dev.saul.builder.model;

public class Director {
    private IHouseBuilder builder;

    public Director(IHouseBuilder builder) {
        this.builder = builder;
    }

    public House construct() {
        builder.buildGarage();
        builder.buildGarden();
        builder.buildPool();
        builder.buildStatues();
        return builder.getResult();
    }
}
