package presentation;
import domain.*;
import java.io.*;
import java.util.*;

public class Interface {

    private Country country;
    private Scanner sc;

    public Interface() {
        this.country = new Country();
        this.sc = new Scanner(System.in);
        // to be completed later when we cover persistence
    }

    public void deleteCity() {
        // Implementation pending
    }

    public void deleteMunicipality() {
        // Implementation pending
    }

    public void deleteProvince() {
        // Implementation pending
    }

    public void save() {
        // to be implemented later when we cover persistence
    }

    public static void help() {
        System.out.println(
            "Please enter one of the following commands:\n" +
            " addProvince: add a province\n" +
            " addMunicipality: add a municipality\n" +
            " addCity: add a city\n" +
            " list: list the content\n" +
            " read: initial data input\n" +
            " deleteCity: delete a city\n" +
            " deleteMunicipality: delete a municipality\n" +
            " deleteProvince: delete a province\n" +
            " exit: exit the program\n"
        );
    }

    public boolean processRequest(String[] input) {
        if (input.length == 1) {
            if (input[0].equals("addProvince")) { addProvince(); }
            else if (input[0].equals("addMunicipality")) { addMunicipality(); }
            else if (input[0].equals("addCity")) { addCity(); }
            else if (input[0].equals("read")) { read(); }
            else if (input[0].equals("list")) { System.out.println(input); }
            else if (input[0].equals("help")) { help(); }
            else if (input[0].equals("deleteProvince")) deleteProvince();
            else if (input[0].equals("deleteMunicipality")) deleteMunicipality();
            else if (input[0].equals("deleteCity")) deleteCity();
            else if (input[0].equals("exit")) {
                save();
                return false; // no more requests will be processed
            }
        } else {
            System.out.println("Invalid request");
            help();
        }
        return true; // continue processing requests
    }

    public void addProvince() {
        // to be implemented
    }

    public void addMunicipality() {
        // to be implemented
    }

    public void addCity() {
        // to be implemented
    }

    public String[] readRequest() {
        System.out.print("?> ");
        String line = sc.nextLine();
        return line.split(" ");
    }

    public void read() { // initial data input
        String provinceName, municipalityName, cityName;
        do {
            System.out.print("Enter the name of the province (<enter> to finish): ");
            provinceName = sc.nextLine();
            if (!provinceName.equals("")) {
                Province province = new Province(provinceName);
                do {
                    System.out.print("Enter the name of the municipality (<enter> to finish): ");
                    municipalityName = sc.nextLine();
                    if (!municipalityName.equals("")) {
                        Municipality municipality = new Municipality(municipalityName);
                        do {
                            System.out.print("Enter the name of the city (<enter> to finish): ");
                            cityName = sc.nextLine();
                            if (!cityName.equals("")) {
                                System.out.print("Enter the population of the city: ");
                                int population = sc.nextInt();
                                sc.nextLine();
                                City city = new City(cityName, population);
                                municipality.add(city);
                            }
                        } while (!cityName.equals(""));
                        province.add(municipality);
                    }
                } while (!municipalityName.equals(""));
                country.add(province);
            }
        } while (!provinceName.equals(""));
    }
}
