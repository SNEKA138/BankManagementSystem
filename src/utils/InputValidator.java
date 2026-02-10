package utils;

import java.util.regex.Pattern;

/**
 * InputValidator Utility Class
 * ----------------------------
 * This class is used to validate user inputs
 * before storing them in the database.
 *
 * Why this class exists:
 * - Prevent invalid data entry
 * - Improve data consistency
 * - Make code reusable & clean
 *
 * Academic Note:
 * Utility classes contain only static methods.
 * No database or business logic is written here.
 */
public class InputValidator {

    // ---------- Regular Expression Patterns ----------
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("^(?=.*[0-9])(?=.*[@#$%^&+=]).{6,}$");

    // ---------- Email Validation ----------
    public static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    // ---------- Password Validation ----------
    // Password rules:
    // - Minimum 6 characters
    // - At least 1 number
    // - At least 1 special character
    public static boolean isValidPassword(String password) {
        if (password == null) {
            return false;
        }
        return PASSWORD_PATTERN.matcher(password).matches();
    }

    // ---------- Amount Validation ----------
    // Used for deposit and withdrawal
    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }

    // ---------- Credit Score Validation ----------
    // Typical credit score range: 300 - 900
    public static boolean isValidCreditScore(int score) {
        return score >= 300 && score <= 900;
    }

    // ---------- Income Validation ----------
    public static boolean isValidIncome(double income) {
        return income > 0;
    }

    // ---------- Account Status Validation ----------
    public static boolean isValidAccountStatus(String status) {
        return status != null &&
               (status.equalsIgnoreCase("ACTIVE") ||
                status.equalsIgnoreCase("FROZEN"));
    }
}
