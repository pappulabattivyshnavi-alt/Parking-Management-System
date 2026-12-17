
import java.util.Scanner;

public class ParkingManagement {

    static String[] vehicles = new String[10];
    static int count = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== PARKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. View Parked Vehicles");
            System.out.println("3. Remove Vehicle");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    if (count < vehicles.length) {
                        System.out.print("Enter Vehicle Number: ");
                        String number = sc.nextLine();

                        vehicles[count] = number;
                        count++;

                        System.out.println("Vehicle Parked Successfully!");
                    } else {
                        System.out.println("Parking is Full!");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No Vehicles Parked!");
                    } else {
                        System.out.println("\nParked Vehicles:");

                        for (int i = 0; i < count; i++) {
                            System.out.println(
                                (i + 1) + ". " + vehicles[i]
                            );
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Vehicle Number to Remove: ");
                    String remove = sc.nextLine();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (vehicles[i].equalsIgnoreCase(remove)) {

                            for (int j = i; j < count - 1; j++) {
                                vehicles[j] = vehicles[j + 1];
                            }

                            vehicles[count - 1] = null;
                            count--;

                            found = true;
                            System.out.println("Vehicle Removed Successfully!");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Vehicle Not Found!");
                    }
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
