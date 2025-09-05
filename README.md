# 🏠 Builder Pattern - House Project

Este proyecto implementa el **patrón de diseño Builder** aplicado a la
entidad `House`, siguiendo el paradigma **MVC** y buenas prácticas de
desarrollo en Java.

## 📌 Descripción

La clase `House` representa una vivienda que puede tener distintas
configuraciones (garage, jardín, piscina, estatuas decorativas).\
Mediante el **patrón Builder** se crean diferentes tipos de casas sin
necesidad de constructores con múltiples parámetros.

### Tipos de casa implementados

-   `HouseWithGarageBuilder`
-   `HouseWithSwimmingPoolBuilder`
-   `HouseWithFancyStatuesBuilder`
-   `HouseWithGardenBuilder`

Cada builder se encarga de construir únicamente la característica
asignada.

------------------------------------------------------------------------

## 📂 Estructura del proyecto

    src/
     ├── controller/
     │   └── HouseController.java
     ├── model/
     │   └── House.java
     │   ├── IHouseBuilder.java
     │   ├── HouseWithGarageBuilder.java
     │   ├── HouseWithSwimmingPoolBuilder.java
     │   ├── HouseWithFancyStatuesBuilder.java
     │   ├── HouseWithGardenBuilder.java
     │   └── Director.java

------------------------------------------------------------------------

## 📊 Diagrama de clases

``` mermaid
classDiagram
    class House {
        -boolean hasGarage
        -boolean hasGarden
        -boolean hasPool
        -boolean hasStatues
    }

    class IHouseBuilder {
        <<interface>>
        +buildGarage()
        +buildGarden()
        +buildPool()
        +buildStatues()
        +getResult(): House
    }

    class HouseWithGarageBuilder
    class HouseWithSwimmingPoolBuilder
    class HouseWithFancyStatuesBuilder
    class HouseWithGardenBuilder

    class Director {
        -IHouseBuilder builder
        +construct(): House
    }

    class HouseController {
        +createHouse(IHouseBuilder): House
    }

    class HouseView

    HouseController --> Director
    Director --> IHouseBuilder
    IHouseBuilder <|.. HouseWithGarageBuilder
    IHouseBuilder <|.. HouseWithSwimmingPoolBuilder
    IHouseBuilder <|.. HouseWithFancyStatuesBuilder
    IHouseBuilder <|.. HouseWithGardenBuilder
    House <-- IHouseBuilder
    HouseView --> HouseController
```

------------------------------------------------------------------------

## ✅ Pruebas unitarias

Se han implementado pruebas unitarias con **JUnit 5**, asegurando un
mínimo de **70% de cobertura**.\
Ejemplo de prueba:

``` java
@Test
void testHouseWithGarage() {
    House house = controller.createHouse(new HouseWithGarageBuilder());
    assertTrue(house.hasGarage());
    assertFalse(house.hasGarden());
    assertFalse(house.hasPool());
    assertFalse(house.hasStatues());
}
```

------------------------------------------------------------------------

## 📸 Evidencia de cobertura

![](./tests.png)

------------------------------------------------------------------------
