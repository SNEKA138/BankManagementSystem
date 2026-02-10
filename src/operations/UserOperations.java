package operations;

import db.DBConnection;
import utils.LoanEligibilityChecker;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

/**
 * UserOperations
 * --------------
 * Handles all bank user related operations.
 * Includes registration, login, and post-login dashboard.
 */
public class UserOperations {

    private final Scanner sc = new Scanner(System.in);

    /* ================= USER REGISTRATION ================= */
    public void register() {
        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            System.out.print("Enter Monthly Income: ");
            double income = sc.nextDouble();

            System.out.print("Enter Credit Score: ");
            int creditScore = sc.nextInt();

            System.out.print("Enter Existing Loan Amount: ");
            double existingLoan = sc.nextDouble();
            sc.nextLine();

            String accountNumber = "AC" + System.currentTimeMillis();

            String sql = "INSERT INTO users " +
                    "(name, email, password, account_number, monthly_income, credit_score, existing_loans) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, accountNumber);
            ps.setDouble(5, income);
            ps.setInt(6, creditScore);
            ps.setDouble(7, existingLoan);

            ps.executeUpdate();

            System.out.println("✔ Registration successful");
            System.out.println("Account Number: " + accountNumber);

        } catch (Exception e) {
            System.out.println("Registration failed");
            e.printStackTrace();
        }
    }

    /* ================= USER LOGIN ================= */
    public void login() {
        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            String sql = "SELECT account_number FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String accountNumber = rs.getString("account_number");
                System.out.println("✔ Login successful");
                userDashboard(accountNumber);
            } else {
                System.out.println("✖ Invalid credentials");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* ================= USER DASHBOARD ================= */
    private void userDashboard(String accountNumber) {
        while (true) {
            System.out.println("\n-------- USER DASHBOARD --------");
            System.out.println("1. View Account Details");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Loan Eligibility");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    viewAccountDetails(accountNumber);
                    break;
                case 2:
                    depositMoney(accountNumber);
                    break;
                case 3:
                    withdrawMoney(accountNumber);
                    break;
                case 4:
                    checkLoanEligibility(accountNumber);
                    break;
                case 5:
                    System.out.println("Logged out successfully");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    /* ================= VIEW ACCOUNT DETAILS ================= */
    private void viewAccountDetails(String accountNumber) {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT name, email, balance, account_status FROM users WHERE account_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, accountNumber);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n----- ACCOUNT DETAILS -----");
                System.out.println("Name   : " + rs.getString("name"));
                System.out.println("Email  : " + rs.getString("email"));
                System.out.println("Balance: " + rs.getDouble("balance"));
                System.out.println("Status : " + rs.getString("account_status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* ================= DEPOSIT ================= */
    private void depositMoney(String accountNumber) {
        try (Connection con = DBConnection.getConnection()) {

            if (isAccountFrozen(accountNumber)) {
                System.out.println("✖ Account is FROZEN. Transaction not allowed.");
                return;
            }

            System.out.print("Enter amount to deposit: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            String sql = "UPDATE users SET balance = balance + ? WHERE account_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setString(2, accountNumber);
            ps.executeUpdate();

            System.out.println("✔ Amount deposited successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* ================= WITHDRAW ================= */
    private void withdrawMoney(String accountNumber) {
        try (Connection con = DBConnection.getConnection()) {

            if (isAccountFrozen(accountNumber)) {
                System.out.println("✖ Account is FROZEN. Transaction not allowed.");
                return;
            }

            System.out.print("Enter amount to withdraw: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            String sql = "UPDATE users SET balance = balance - ? WHERE account_number=? AND balance >= ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setString(2, accountNumber);
            ps.setDouble(3, amount);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✔ Withdrawal successful");
            } else {
                System.out.println("✖ Insufficient balance");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* ================= LOAN ELIGIBILITY ================= */
    private void checkLoanEligibility(String accountNumber) {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT monthly_income, credit_score, existing_loans FROM users WHERE account_number=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, accountNumber);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                double income = rs.getDouble("monthly_income");
                int creditScore = rs.getInt("credit_score");
                double loans = rs.getDouble("existing_loans");

                boolean eligible =
                        LoanEligibilityChecker.isEligible(income, creditScore, loans);

                if (eligible) {
                    System.out.println("✔ You are ELIGIBLE for a loan");
                } else {
                    System.out.println("✖ You are NOT eligible for a loan");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* ================= CHECK ACCOUNT STATUS ================= */
    private boolean isAccountFrozen(String accountNumber) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT account_status FROM users WHERE account_number=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, accountNumber);

        ResultSet rs = ps.executeQuery();
        rs.next();

        return rs.getString("account_status").equalsIgnoreCase("FROZEN");
    }
}
