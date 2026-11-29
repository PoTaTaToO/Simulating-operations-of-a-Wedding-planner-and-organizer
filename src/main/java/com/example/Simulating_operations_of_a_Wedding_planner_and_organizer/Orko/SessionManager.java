package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

public class SessionManager {

    private static Account currentAccount;

    // Set logged-in account
    public static void login(Account account) {
        currentAccount = account;
    }

    // Get currently logged-in account
    public static Account getCurrentAccount() {
        return currentAccount;
    }

    // Check whether a user is logged in
    public static boolean isLoggedIn() {
        return currentAccount != null;
    }

    // Get current user's role
    public static String getCurrentRole() {
        if (currentAccount == null) {
            return null;
        }

        return currentAccount.getRole();
    }

    // Logout current user
    public static void logout() {
        currentAccount = null;
    }
}