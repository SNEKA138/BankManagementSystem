package models;

/**
 * User POJO (Plain Old Java Object)
 * --------------------------------
 * This class represents a Bank User entity.
 * It directly maps to the "users" table in the database.
 *
 * Purpose:
 * - Store user-related data
 * - Transfer data between layers (DB ↔ Operations ↔ App)
 *
 * This class contains:
 * - Private data members
 * - Constructors
 * - Getters and Setters
 * - toString() method (for display purposes)
 *
 * Academic Note:
 * POJO classes should NOT contain business logic.
 */
public class User {

    // ---------- Data Members ----------
    private int userId;
    private String name;
    private String email;
    private String password;
    private String accountNumber;
    private double balance;
    private double monthlyIncome;
    private int creditScore;
    private double existingLoans;
    private String accountStatus; // ACTIVE / FROZEN

    // ---------- Constructors ----------

    // Default constructor (required for flexibility)
    public User() {
    }

    // Constructor without userId (used during registration)
    public User(String name, String email, String password, String accountNumber,
                double balance, double monthlyIncome, int creditScore,
                double existingLoans, String accountStatus) {

        this.name = name;
        this.email = email;
        this.password = password;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.monthlyIncome = monthlyIncome;
        this.creditScore = creditScore;
        this.existingLoans = existingLoans;
        this.accountStatus = accountStatus;
    }

    // Constructor with all fields (used while fetching from DB)
    public User(int userId, String name, String email, String password,
                String accountNumber, double balance, double monthlyIncome,
                int creditScore, double existingLoans, String accountStatus) {

        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.monthlyIncome = monthlyIncome;
        this.creditScore = creditScore;
        this.existingLoans = existingLoans;
        this.accountStatus = accountStatus;
    }

    // ---------- Getters and Setters ----------

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Password getter/setter (used internally only)
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setMonthlyIncome(double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    public int getCreditScore() {
        return creditScore;
    }

    public void setCreditScore(int creditScore) {
        this.creditScore = creditScore;
    }

    public double getExistingLoans() {
        return existingLoans;
    }

    public void setExistingLoans(double existingLoans) {
        this.existingLoans = existingLoans;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    // ---------- toString() ----------
    // Password is intentionally excluded for security reasons
    @Override
    public String toString() {
        return "User Details {" +
                "User ID=" + userId +
                ", Name='" + name + '\'' +
                ", Email='" + email + '\'' +
                ", Account Number='" + accountNumber + '\'' +
                ", Balance=" + balance +
                ", Monthly Income=" + monthlyIncome +
                ", Credit Score=" + creditScore +
                ", Existing Loans=" + existingLoans +
                ", Account Status='" + accountStatus + '\'' +
                '}';
    }
}
