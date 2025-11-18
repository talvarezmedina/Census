package domain;

import java.util.ArrayList;

public class Country {
    private String name;
    private ArrayList<Province> provinces = new ArrayList<>();

    /* public Country add(Province province) {
        provinces.add(province);
        return this;   // allows chaining: country.add(p1).add(p2);
    } */

    public void add(Province province) {
        this.provinces.add(province);
    }

    public String getName() {
        return name;
    }

    public Country setName(String name_) {
        this.name = name_;
        return this;  // fluent setter
    }

    public int getPopulation() {
        int total = 0;
        for (Province p : provinces) {
            total += p.getPopulation();
        }
        return total;
    }

    public ArrayList<Province> getProvinces() {
        return provinces;
    }

    public Province getProvince(int i) {
        if (i < 0 || i >= provinces.size()) {
            return null;
        }
        return provinces.get(i);
    }

    public int size() {
        return provinces.size();
    }

    @Override
    public String toString() {
        return "Country{name='" + name + "', provinces=" + provinces + "}";
    }
}

