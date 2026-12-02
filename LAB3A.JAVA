
import java.util.Scanner;

abstract class EnergySource {

    int sourceID;
    String sourceName;
    double energyGenerated;

    EnergySource(int id, String name, double energy) {
        sourceID = id;
        sourceName = name;
        energyGenerated = energy;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println("Source ID: " + sourceID);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
    }
}

class SolarEnergy extends EnergySource {

    SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {

    WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Solar Energy");
        System.out.println("2. Wind Energy");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter Source ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Source Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Energy Generated: ");
        double energy = sc.nextDouble();

        EnergySource e;

        if (choice == 1) {
            e = new SolarEnergy(id, name, energy);
        } else if (choice == 2) {
            e = new WindEnergy(id, name, energy);
        } else {
            System.out.println("Invalid Choice!");
            return;
        }

        System.out.println("\n----- Energy Details -----");
        e.display();
    }
}
