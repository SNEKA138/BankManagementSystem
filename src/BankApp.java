import java.util.Scanner;
import operations.UserOperations;
import operations.OfficerOperations;

public class BankApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserOperations userOps = new UserOperations();
        OfficerOperations officerOps = new OfficerOperations();

        int choice;

        do {
            System.out.println("\n====================================");
            System.out.println("  JAVA CONSOLE BANK MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Bank User");
            System.out.println("2. Bank Officer (Admin)");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                sc.next();
            }
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    userMenu(sc, userOps);
                    break;

                case 2:
                    officerOps.login();
                    break;

                case 3:
                    System.out.println("Thank you for using the Bank System.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 3);

        sc.close();
    }

    // ---------------- USER MENU ----------------
    private static void userMenu(Scanner sc, UserOperations userOps) {
        int option;

        do {
            System.out.println("\n-------- BANK USER MENU --------");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Back");
            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                sc.next();
            }
            option = sc.nextInt();

            switch (option) {
                case 1:
                    userOps.register();
                    break;

                case 2:
                    userOps.login();
                    break;

                case 3:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (option != 3);
    }
}
