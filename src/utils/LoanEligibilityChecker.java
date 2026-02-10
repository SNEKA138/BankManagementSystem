package utils;

/**
 * LoanEligibilityChecker
 * ---------------------
 * This utility class checks whether a user is eligible for a loan
 * based on simple banking rules.
 *
 * Academic-friendly logic:
 * - Monthly income
 * - Credit score
 * - Existing loan amount
 *
 * NOTE:
 * This class contains ONLY business logic.
 * No database or input/output code here.
 */
public class LoanEligibilityChecker {

    // Minimum rules (can be explained easily in viva)
    private static final double MIN_INCOME = 30000;   // ₹30,000 per month
    private static final int MIN_CREDIT_SCORE = 650;  // Standard banking score
    private static final double MAX_EXISTING_LOAN = 500000; // ₹5,00,000

    /**
     * Checks loan eligibility.
     *
     * @param monthlyIncome   user's monthly income
     * @param creditScore     user's credit score
     * @param existingLoans   user's current loan amount
     * @return true if eligible, false otherwise
     */
    public static boolean isEligible(double monthlyIncome,
                                     int creditScore,
                                     double existingLoans) {

        if (monthlyIncome < MIN_INCOME) {
            return false;
        }

        if (creditScore < MIN_CREDIT_SCORE) {
            return false;
        }

        if (existingLoans >= MAX_EXISTING_LOAN) {
            return false;
        }

        return true;
    }

    /**
     * Returns maximum loan amount allowed
     * (Optional method – useful for explanation)
     */
    public static double getMaximumLoanAmount(double monthlyIncome) {
        return monthlyIncome * 10; // simple rule: 10x monthly income
    }
}
