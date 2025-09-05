package dev.saul.builder.model;


public class HouseWithSwimmingPoolBuilder implements IHouseBuilder {
    private House.HouseBuilder builder = new House.HouseBuilder();

    @Override
    public void buildGarage() { /* vacío */ }

    @Override
    public void buildGarden() { /* vacío */ }

    @Override
    public void buildPool() { builder.withPool(); }

    @Override
    public void buildStatues() { /* vacío */ }

    @Override
    public House getResult() { return builder.build(); }
}