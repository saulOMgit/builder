package dev.saul.builder;
import dev.saul.builder.controller.HouseController;
import dev.saul.builder.model.House;
import dev.saul.builder.model.HouseWithFancyStatuesBuilder;
import dev.saul.builder.model.HouseWithGarageBuilder;
import dev.saul.builder.model.HouseWithGardenBuilder;
import dev.saul.builder.model.HouseWithSwimmingPoolBuilder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HouseTest {

    private final HouseController controller = new HouseController();

    @Test
    void testHouseWithGarage() {
        House house = controller.createHouse(new HouseWithGarageBuilder());
        assertTrue(house.hasGarage());
        assertFalse(house.hasGarden());
        assertFalse(house.hasPool());
        assertFalse(house.hasStatues());
    }

    @Test
    void testHouseWithSwimmingPool() {
        House house = controller.createHouse(new HouseWithSwimmingPoolBuilder());
        assertFalse(house.hasGarage());
        assertFalse(house.hasGarden());
        assertTrue(house.hasPool());
        assertFalse(house.hasStatues());
    }

    @Test
    void testHouseWithFancyStatues() {
        House house = controller.createHouse(new HouseWithFancyStatuesBuilder());
        assertFalse(house.hasGarage());
        assertFalse(house.hasGarden());
        assertFalse(house.hasPool());
        assertTrue(house.hasStatues());
    }

    @Test
    void testHouseWithGarden() {
        House house = controller.createHouse(new HouseWithGardenBuilder());
        assertFalse(house.hasGarage());
        assertTrue(house.hasGarden());
        assertFalse(house.hasPool());
        assertFalse(house.hasStatues());
    }
}
