package VehicleRental;
import java.io.*;
import java.util.*;

class Vehicle implements Serializable {
    String name;
    String type;
    boolean isRented;

    public Vehicle(String name, String type) {
        this.name = name;
        this.type = type;
        this.isRented = false;
    }

    public void display() {
        System.out.println(name + " (" + type + ") - " + (isRented ? "Rented" : "Available"));
    }
}

public class VehicleRentalSystem {
    static final String FILE_NAME = "vehicles.dat";
    static ArrayList<Vehicle> vehicles = loadData();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- VEHICLE RENTAL SYSTEM ---");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Rent Vehicle");
            System.out.println("3. Show Vehicles");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addVehicle(); break;
                case 2: rentVehicle(); break;
                case 3: showVehicles(); break;
                case 4: saveData(); System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void addVehicle() {
        System.out.print("Enter vehicle name: ");
        String name = sc.nextLine();
        System.out.print("Enter vehicle type: ");
        String type = sc.nextLine();
        vehicles.add(new Vehicle(name, type));
        saveData();
        System.out.println("Vehicle added successfully!");
    }

    static void rentVehicle() {
        System.out.print("Enter vehicle name to rent: ");
        String name = sc.nextLine();
        for (Vehicle v : vehicles) {
            if (v.name.equalsIgnoreCase(name)) {
                if (!v.isRented) {
                    v.isRented = true;
                    saveData();
                    System.out.println("Vehicle rented successfully!");
                } else {
                    System.out.println("Vehicle already rented.");
                }
                return;
            }
        }
        System.out.println("Vehicle not found.");
    }

    static void showVehicles() {
        System.out.println("\n--- VEHICLE LIST ---");
        for (Vehicle v : vehicles) v.display();
    }

    static void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(vehicles);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    static ArrayList<Vehicle> loadData() {
        ArrayList<Vehicle> list = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            list = (ArrayList<Vehicle>) ois.readObject();
        } catch (FileNotFoundException e) {
            // file doesn't exist yet
        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
        return list;
    }
}
