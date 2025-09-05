package dev.saul.builder.model;

public class HouseWithGarageBuilder implements IHouseBuilder {
    private House.HouseBuilder builder = new House.HouseBuilder();

    @Override
    public void buildGarage() { builder.withGarage(); }

    @Override
    public void buildGarden() { /* vacío */ }

    @Override
    public void buildPool() { /* vacío */ }

    @Override
    public void buildStatues() { /* vacío */ }

    @Override
    public House getResult() { return builder.build(); }
}

