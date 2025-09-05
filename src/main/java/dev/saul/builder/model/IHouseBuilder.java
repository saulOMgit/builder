package dev.saul.builder.model;

public interface IHouseBuilder {
    void buildGarage();
    void buildGarden();
    void buildPool();
    void buildStatues();
    House getResult();
}