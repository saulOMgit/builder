package dev.saul.builder.model;

public class HouseWithFancyStatuesBuilder implements IHouseBuilder {
    private House.HouseBuilder builder = new House.HouseBuilder();

    @Override
    public void buildGarage() { /* vacío */ }

    @Override
    public void buildGarden() { /* vacío */ }

    @Override
    public void buildPool() { /* vacío */ }

    @Override
    public void buildStatues() { builder.withStatues(); }

    @Override
    public House getResult() { return builder.build(); }
}