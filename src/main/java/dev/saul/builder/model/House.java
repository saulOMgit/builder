package dev.saul.builder.model;

public class House {
    private boolean hasGarage;
    private boolean hasGarden;
    private boolean hasPool;
    private boolean hasStatues;

    
    private House(HouseBuilder builder) {
        this.hasGarage = builder.hasGarage;
        this.hasGarden = builder.hasGarden;
        this.hasPool = builder.hasPool;
        this.hasStatues = builder.hasStatues;
    }


    public boolean hasGarage() { return hasGarage; }
    public boolean hasGarden() { return hasGarden; }
    public boolean hasPool() { return hasPool; }
    public boolean hasStatues() { return hasStatues; }

    @Override
    public String toString() {
        return "House [garage=" + hasGarage +
                ", garden=" + hasGarden +
                ", pool=" + hasPool +
                ", statues=" + hasStatues + "]";
    }


    public static class HouseBuilder {
        private boolean hasGarage;
        private boolean hasGarden;
        private boolean hasPool;
        private boolean hasStatues;

        public HouseBuilder withGarage() {
            this.hasGarage = true;
            return this;
        }

        public HouseBuilder withGarden() {
            this.hasGarden = true;
            return this;
        }

        public HouseBuilder withPool() {
            this.hasPool = true;
            return this;
        }

        public HouseBuilder withStatues() {
            this.hasStatues = true;
            return this;
        }

        public House build() {
            return new House(this);
        }
    }
}