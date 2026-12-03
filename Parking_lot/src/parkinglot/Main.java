package parkinglot;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ParkingLot lot = new ParkingLot("City Parking");

        while (true) {

            System.out.println("\n===== PARKING LOT SYSTEM =====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Unpark Vehicle");
            System.out.println("3. Display Parking Status");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("1. Bike");
                    System.out.println("2. Car");
                    System.out.println("3. Truck");

                    System.out.print("Select Vehicle Type: ");
                    int type = sc.nextInt();

                    System.out.print("Enter Vehicle Number: ");
                    String number = sc.next();

                    Vehicle vehicle = null;

                    switch (type) {
                        case 1:
                            vehicle = new Bike(number);
                            break;

                        case 2:
                            vehicle = new Car(number);
                            break;

                        case 3:
                            vehicle = new Truck(number);
                            break;

                        default:
                            System.out.println("Invalid Vehicle Type!");
                    }

                    if (vehicle != null) {
                        lot.parkVehicle(vehicle);
                    }
                    break;

                case 2:
                    System.out.print("Enter Vehicle Number: ");
                    String vehicleNumber = sc.next();

                    lot.unparkVehicle(vehicleNumber);
                    break;

                case 3:
                    lot.displayStatus();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
