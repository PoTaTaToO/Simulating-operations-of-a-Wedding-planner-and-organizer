package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class AccountManager {

    private static final String FILE_NAME = "accounts.dat";

    private static final int SALT_LENGTH = 16;
    private static final int ITERATIONS = 65536;
    private static final int KEY_LENGTH = 256;

    private static List<Account> accounts = loadAccounts();

    // Signup: create a new account
    public static String registerAccount(
            String username,
            String email,
            String password,
            String role) {

        if (username == null || username.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()
                || role == null || role.trim().isEmpty()) {

            return "Please fill in all fields.";
        }

        username = username.trim();
        email = email.trim();

        if (!role.equals("Planner") && !role.equals("Client")) {
            return "Please select a valid role.";
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            return "Please enter a valid email address.";
        }

        if (password.length() < 6) {
            return "Password must contain at least 6 characters.";
        }

        for (Account account : accounts) {

            if (account.getUsername().equalsIgnoreCase(username)) {
                return "Username already exists.";
            }

            if (account.getEmail().equalsIgnoreCase(email)) {
                return "Email already exists.";
            }
        }

        try {
            String salt = generateSalt();
            String passwordHash = hashPassword(password, salt);

            Account newAccount = new Account(
                    username,
                    email,
                    passwordHash,
                    salt,
                    role
            );

            accounts.add(newAccount);

            if (saveAccounts()) {
                return "SUCCESS";
            } else {
                accounts.remove(newAccount);
                return "Unable to save account.";
            }

        } catch (Exception e) {
            return "Account creation failed: " + e.getMessage();
        }
    }

    // Login: verify username and password
    public static Account login(String username, String password) {

        if (username == null || password == null) {
            return null;
        }

        for (Account account : accounts) {

            if (account.getUsername().equalsIgnoreCase(username.trim())) {

                try {
                    String enteredHash = hashPassword(
                            password,
                            account.getPasswordSalt()
                    );

                    byte[] savedHash = Base64.getDecoder().decode(
                            account.getPasswordHash()
                    );

                    byte[] enteredHashBytes = Base64.getDecoder().decode(
                            enteredHash
                    );

                    if (MessageDigest.isEqual(savedHash, enteredHashBytes)) {
                        return account;
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        return null;
    }

    // Generate a random salt
    private static String generateSalt() {

        byte[] salt = new byte[SALT_LENGTH];

        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);

        return Base64.getEncoder().encodeToString(salt);
    }

    // Hash password using PBKDF2
    private static String hashPassword(String password, String salt)
            throws Exception {

        byte[] saltBytes = Base64.getDecoder().decode(salt);

        PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                saltBytes,
                ITERATIONS,
                KEY_LENGTH
        );

        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance(
                    "PBKDF2WithHmacSHA256"
            );

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return Base64.getEncoder().encodeToString(hash);

        } finally {
            spec.clearPassword();
        }
    }

    // Save all accounts into binary file
    private static boolean saveAccounts() {

        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {

            output.writeObject(accounts);
            return true;

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Load accounts from binary file
    @SuppressWarnings("unchecked")
    private static List<Account> loadAccounts() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {

            return (List<Account>) input.readObject();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Get all registered accounts
    public static List<Account> getAllAccounts() {
        return new ArrayList<>(accounts);
    }
}