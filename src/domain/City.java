package domain;

public class City {
    
    private String name;
    private int population;

    public City(String name_, int population_) {
        this.name = name_;
        this.population = population_;
    }

    @Override
    public String toString() {
        return "City[name='" + name + "', population=" + population + "]";
    }

    public int getPopulation() {
        return population;
    }

    public String getName() {
        return name;
    }
}


