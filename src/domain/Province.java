package domain;

import java.util.ArrayList;

public class Province {
    private String name;
    private ArrayList<Municipality> municipalities;

    public Province(String name_) {
        this.name = name_;
        this.municipalities = new ArrayList<>();
    }

    /* public Province add(Municipality municipality) {
        municipalities.add(municipality);
        return this;   // enables chaining
    } */

    public void add(Municipality municipality) {
        municipalities.add(municipality);
    }

    public String getName() {
        return name;
    }

    public int getPopulation() {
        int total = 0;
        for (Municipality m : municipalities) {
            total += m.getPopulation();
        }
        return total;
    }

    public ArrayList<Municipality> getMunicipalities() {
        return municipalities;
    }

    public Municipality getMunicipality(int i) {
        if (i < 0 || i >= municipalities.size()) {
            return null;
        }
        return municipalities.get(i);
    }

    public int size() {
        return municipalities.size();
    }

    @Override
    public String toString() {
        return "Province{name='" + name + "', municipalities=" + municipalities + "}";
    }
}

