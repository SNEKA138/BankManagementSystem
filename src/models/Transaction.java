package models;

import java.time.LocalDateTime;

/**
 * Transaction POJO (Plain Old Java Object)
 * ---------------------------------------
 * This class represents a bank transaction.
 * It maps directly to the "transactions" table in the database.
 *
 * Used for:
 * - Recording deposits and withdrawals
 * - Displaying transaction history
 *
 * Academic Note:
 * - No business logic here
 * - Only data + getters/setters
 */
public class Transaction {

    // ---------- Data Members ----------
    private int transactionId;
    private String accountNumber;
    private String type;        // DEPOSIT / WITHDRAW
    private double amount;
    private LocalDateTime date; // Transaction date & time

    // ---------- Constructors ----------

    // Default constructor
    public Transaction() {
    }

    // Constructor without transactionId (used while inserting)
    public Transaction(String accountNumber, String type, double amount, LocalDateTime date) {
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    // Constructor with all fields (used while fetching from DB)
    public Transaction(int transactionId, String accountNumber, String type,
                       double amount, LocalDateTime date) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    // ---------- Getters and Setters ----------

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    // ---------- toString() ----------
    @Override
    public String toString() {
        return "Transaction {" +
                "Transaction ID=" + transactionId +
                ", Account Number='" + accountNumber + '\'' +
                ", Type='" + type + '\'' +
                ", Amount=" + amount +
                ", Date=" + date +
                '}';
    }
}
