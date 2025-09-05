package dev.saul.builder.controller;

import dev.saul.builder.model.Director;
import dev.saul.builder.model.IHouseBuilder;
import dev.saul.builder.model.House;

public class HouseController {

    public House createHouse(IHouseBuilder builder) {
        Director director = new Director(builder);
        return director.construct();
    }
}