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

    public static void menu() {
        System.out.println(
                "Please enter one of the following commands:\n" +
                        " (1) - Read initial data input \n" +
                        " (2) - Add a province\n" +
                        " (3) - Add a Municipality to a Province \n" +
                        " (4) - Add a City to a Municipality\n" +
                        " (5) - Showing country's summary \n" +
                        " (6) - Showing total population \n" +
                        " (7) - Delete a City \n" +
                        " (8) - Delete a Municipality \n" +
                        " (9) - Delete a Province \n" +
                        " (0) - Exit and save the program\n"
        );
    }

    public String readRequest() {
        System.out.print("?> ");
        String line = sc.nextLine();
        return line;
    }

    public boolean processRequest(String option) {
        switch (option) {
            case "1":
                // System.out.println("Reading user's input \n");
                read();
                break;
            case "2":
                //System.out.println("Add a new Province \n");
                addProvince();
                break;
            case "3":
                //System.out.println("Add a Municipality to a Province \n");
                addMunicipality();
                break;
            case "4":
                //System.out.println("Add a City to a Municipality \n");
                addCity();
                break;
            case "5":
                //System.out.println("Showing country's summary \n");
                //countrySummary();
                break;
            case "6":
                //System.out.println("Showing total population \n");
                //showTotalPopulation();
                break;
            case "7":
                //System.out.println("Delete a City \n");
                deleteCity();
                break;
            case "8":
                //System.out.println("Delete a Municipality \n");
                deleteMunicipality();
                break;
            case "9":
                //System.out.println("Delete a Province \n");
                deleteProvince();
                break;
            case "0":
                System.out.println("Saving data in file... \n");
                System.out.println("Good bye! \n");
                return false;
        }
        return true;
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
                        } while (cityName.equals(""));
                        province.add(municipality);
                    }
                } while (municipalityName.equals(""));
                country.add(province);
            }
        } while (provinceName.equals(""));
    }

    public void addProvince() {
        String provinceName;
        do{
            System.out.print("Enter the name of the province (<enter> to finish): ");
            provinceName = sc.nextLine();
            if (!provinceName.equals("")) {
                Province province = new Province(provinceName);
                this.country.add(province);
            }
        }while(provinceName.equals(""));
    }

    public void addMunicipality() {
        String municipalityName;
        ArrayList<Province> provinces = this.country.getProvinces();
        System.out.print("Select the province it belongs to: ");
        for(int i = 0; i < provinces.size(); i++){
            System.out.println(i + ". " + provinces.get(i).getName() + "\n");
        }
        Province province = this.country.getProvince(sc.nextInt());
        do{
            System.out.print("Enter the name of the municipality (<enter> to finish): ");
            municipalityName = sc.nextLine();
            if (!municipalityName.equals("")) {
                Municipality municipality = new Municipality(municipalityName);

                province.add(municipality);
            }
        }while(municipalityName.equals(""));
    }

    public void addCity() {
        // Implementation pending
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

    
}
