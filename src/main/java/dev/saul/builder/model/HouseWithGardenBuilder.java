package dev.saul.builder.model;

public class HouseWithGardenBuilder implements IHouseBuilder {
    private House.HouseBuilder builder = new House.HouseBuilder();

    @Override
    public void buildGarage() { /* vacío */ }

    @Override
    public void buildGarden() { builder.withGarden(); }

    @Override
    public void buildPool() { /* vacío */ }

    @Override
    public void buildStatues() { /* vacío */ }

    @Override
    public House getResult() { return builder.build(); }
}
