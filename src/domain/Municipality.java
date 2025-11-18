package domain;
import java.util.ArrayList;

public class Municipality {
    
    private String name;
    private ArrayList<City> cities;

    public Municipality(String name_) {
        this.name = name_;
        this.cities = new ArrayList<>();
    }

    /* public Municipality add(City city) {
        cities.add(city);
        return this;  // enables chaining
    } */

    public void add(City city) {
        cities.add(city);
    }

    public String getName() {
        return name;
    }

    public int getPopulation() {
        int total = 0;
        for (City c : cities) {
            total += c.getPopulation();
        }
        return total;
    }

    // Returns the number of cities
    public int getCities() {
        return cities.size();
    }

    public City getCity(int i) {
        if (i < 0 || i >= cities.size()) {
            return null;
        }
        return cities.get(i);
    }

    @Override
    public String toString() {
        return "Municipality{name='" + name + "', cities=" + cities + "}";
    }
}
