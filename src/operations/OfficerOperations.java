package operations;

import db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

/**
 * OfficerOperations
 * -----------------
 * Handles all admin/officer related operations.
 * Officers can manage user accounts.
 */
public class OfficerOperations {

    private final Scanner sc = new Scanner(System.in);

    /* ================= OFFICER LOGIN ================= */
    public void login() {
        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter Officer Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Officer Password: ");
            String password = sc.nextLine();

            String sql = "SELECT * FROM officers WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("✔ Officer login successful");
                officerDashboard();
            } else {
                System.out.println("✖ Invalid officer credentials");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* ================= OFFICER DASHBOARD ================= */
    private void officerDashboard() {
        while (true) {
            System.out.println("\n-------- OFFICER DASHBOARD --------");
            System.out.println("1. View All Users");
            System.out.println("2. View User Details");
            System.out.println("3. Freeze User Account");
            System.out.println("4. Unfreeze User Account");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    viewAllUsers();
                    break;
                case 2:
                    viewUserDetails();
                    break;
                case 3:
                    freezeAccount();
                    break;
                case 4:
                    unfreezeAccount();
                    break;
                case 5:
                    System.out.println("Officer logged out successfully");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    /* ================= VIEW ALL USERS ================= */
    private void viewAllUsers() {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT account_number, name, email, balance, account_status FROM users";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- ALL USERS -----");
            while (rs.next()) {
                System.out.println("Account No : " + rs.getString("account_number"));
                System.out.println("Name       : " + rs.getString("name"));
                System.out.println("Email      : " + rs.getString("email"));
                System.out.println("Balance    : " + rs.getDouble("balance"));
                System.out.println("Status     : " + rs.getString("account_status"));
                System.out.println("----------------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* ================= VIEW SINGLE USER DETAILS ================= */
    private void viewUserDetails() {
        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter Account Number: ");
            String accountNumber = sc.nextLine();

            String sql = "SELECT * FROM users WHERE account_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, accountNumber);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n----- USER DETAILS -----");
                System.out.println("Name            : " + rs.getString("name"));
                System.out.println("Email           : " + rs.getString("email"));
                System.out.println("Balance         : " + rs.getDouble("balance"));
                System.out.println("Monthly Income  : " + rs.getDouble("monthly_income"));
                System.out.println("Credit Score    : " + rs.getInt("credit_score"));
                System.out.println("Existing Loans  : " + rs.getDouble("existing_loans"));
                System.out.println("Account Status  : " + rs.getString("account_status"));
            } else {
                System.out.println("✖ User not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* ================= FREEZE ACCOUNT ================= */
    private void freezeAccount() {
        updateAccountStatus("FROZEN");
    }

    /* ================= UNFREEZE ACCOUNT ================= */
    private void unfreezeAccount() {
        updateAccountStatus("ACTIVE");
    }

    /* ================= UPDATE ACCOUNT STATUS ================= */
    private void updateAccountStatus(String status) {
        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter Account Number: ");
            String accountNumber = sc.nextLine();

            String sql = "UPDATE users SET account_status=? WHERE account_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, status);
            ps.setString(2, accountNumber);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✔ Account status updated to " + status);
            } else {
                System.out.println("✖ Account not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
