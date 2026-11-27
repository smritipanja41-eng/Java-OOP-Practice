import java.util.ArrayList;
import java.util.Scanner;

class Vehicle {
    protected String vehicleId;
    protected String vehicleName;
    protected double maxSpeed;

    public Vehicle(String vehicleId, String vehicleName, double maxSpeed) {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.maxSpeed = maxSpeed;
    }

    public void displayDetails() {
        System.out.println("ID: " + vehicleId + " | Name: " + vehicleName + " | Max Speed: " + maxSpeed + " km/h");
    }
}

class Bus extends Vehicle {
    private int capacity;

    public Bus(String vehicleId, String vehicleName, double maxSpeed, int capacity) {
        super(vehicleId, vehicleName, maxSpeed);
        this.capacity = capacity;
    }

    @Override
    public void displayDetails() {
        System.out.print("[Campus Bus] ");
        super.displayDetails();
        System.out.println("   Passenger Capacity: " + capacity);
    }
}

class ElectricCart extends Vehicle {
    private int batteryLevel;

    public ElectricCart(String vehicleId, String vehicleName, double maxSpeed, int batteryLevel) {
        super(vehicleId, vehicleName, maxSpeed);
        this.batteryLevel = batteryLevel;
    }

    @Override
    public void displayDetails() {
        System.out.print("[Electric Cart] ");
        super.displayDetails();
        System.out.println("   Battery Level: " + batteryLevel + "%");
    }
}

class SecurityVehicle extends Vehicle {
    private String patrolZone;

    public SecurityVehicle(String vehicleId, String vehicleName, double maxSpeed, String patrolZone) {
        super(vehicleId, vehicleName, maxSpeed);
        this.patrolZone = patrolZone;
    }

    @Override
    public void displayDetails() {
        System.out.print("[Security Vehicle] ");
        super.displayDetails();
        System.out.println("   Patrol Zone: " + patrolZone);
    }
}

public class CampusVehicleSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Vehicle> vehicles = new ArrayList<>();

        System.out.print("Enter number of vehicles to register: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nSelect Vehicle Type (1. Bus, 2. Electric Cart, 3. Security Vehicle): ");
            int type = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Vehicle ID: ");
            String id = sc.nextLine();
            System.out.print("Enter Vehicle Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Max Speed (km/h): ");
            double speed = sc.nextDouble();
            sc.nextLine();

            if (type == 1) {
                System.out.print("Enter Passenger Capacity: ");
                int cap = sc.nextInt();
                sc.nextLine();
                vehicles.add(new Bus(id, name, speed, cap));
            } else if (type == 2) {
                System.out.print("Enter Battery Level (%): ");
                int bat = sc.nextInt();
                sc.nextLine();
                vehicles.add(new ElectricCart(id, name, speed, bat));
            } else {
                System.out.print("Enter Patrol Zone: ");
                String zone = sc.nextLine();
                vehicles.add(new SecurityVehicle(id, name, speed, zone));
            }
        }

        System.out.println("\n--- Campus Vehicle Directory ---");
        for (Vehicle v : vehicles) {
            v.displayDetails();
        }
        sc.close();
    }
}
