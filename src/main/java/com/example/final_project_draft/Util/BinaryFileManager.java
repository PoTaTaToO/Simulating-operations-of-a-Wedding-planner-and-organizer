
package com.example.final_project_draft.Util;

import com.example.final_project_draft.User;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BinaryFileManager {

    private static final String DATA_DIRECTORY = "data";
    private static final String USER_FILE = "users.dat";

    private static User loggedInUser;

    private BinaryFileManager() {
        // Prevent object creation
    }

    // Create data directory if it does not exist
    private static File getDataDirectory() {

        File directory = new File(DATA_DIRECTORY);

        if (!directory.exists()) {
            directory.mkdirs();
        }

        return directory;
    }

    // Get file location
    private static File getFile(String fileName) {

        return new File(getDataDirectory(), fileName);
    }

    // Save any serializable object
    public static synchronized boolean saveData(
            String fileName,
            Object data) {

        if (!(data instanceof Serializable)) {
            System.err.println("Data must implement Serializable.");
            return false;
        }

        File file = getFile(fileName);

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(file))) {

            output.writeObject(data);
            output.flush();

            return true;

        } catch (IOException e) {

            System.err.println("Error saving data: " + e.getMessage());
            e.printStackTrace();

            return false;
        }
    }

    // Load any saved object
    @SuppressWarnings("unchecked")
    public static synchronized <T> T loadData(String fileName) {

        File file = getFile(fileName);

        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            return (T) input.readObject();

        } catch (IOException | ClassNotFoundException e) {

            System.err.println("Error loading data: " + e.getMessage());
            e.printStackTrace();

            return null;
        }
    }

    // Save a list
    public static synchronized <T extends Serializable> boolean saveList(
            String fileName,
            List<T> list) {

        return saveData(fileName, new ArrayList<>(list));
    }

    // Load a list
    @SuppressWarnings("unchecked")
    public static synchronized <T> List<T> loadList(String fileName) {

        Object data = loadData(fileName);

        if (data instanceof List<?>) {
            return (List<T>) data;
        }

        return new ArrayList<>();
    }

    // Load all registered users
    private static List<User> loadUserList() {

        List<User> users = loadList(USER_FILE);

        return users == null ? new ArrayList<>() : users;
    }

    // Save user list
    private static boolean saveUserList(List<User> users) {

        return saveList(USER_FILE, users);
    }

    // Register a new user
    public static synchronized boolean registerUser(User newUser) {

        if (newUser == null
                || newUser.getFullName() == null
                || newUser.getEmail() == null
                || newUser.getUserId() == null
                || newUser.getPassword() == null
                || newUser.getRole() == null) {

            return false;
        }

        List<User> users = loadUserList();

        String email = newUser.getEmail().trim();
        String userId = newUser.getUserId().trim();

        for (User user : users) {

            if (user.getEmail() != null
                    && user.getEmail().equalsIgnoreCase(email)) {

                return false;
            }

            if (user.getUserId() != null
                    && user.getUserId().equalsIgnoreCase(userId)) {

                return false;
            }
        }

        if (!newUser.getRole().equals("Venue Manager")
                && !newUser.getRole().equals("Catering Manager")) {

            return false;
        }

        users.add(newUser);

        return saveUserList(users);
    }

    // Login using email or user ID and password
    public static synchronized User login(
            String emailOrId,
            String password) {

        if (emailOrId == null || password == null) {
            return null;
        }

        String loginValue = emailOrId.trim();

        List<User> users = loadUserList();

        for (User user : users) {

            if (user == null) {
                continue;
            }

            boolean emailMatch =
                    user.getEmail() != null
                            && user.getEmail().equalsIgnoreCase(loginValue);

            boolean idMatch =
                    user.getUserId() != null
                            && user.getUserId().equalsIgnoreCase(loginValue);

            boolean passwordMatch =
                    user.getPassword() != null
                            && user.getPassword().equals(password);

            if ((emailMatch || idMatch) && passwordMatch) {

                loggedInUser = user;

                return user;
            }
        }

        return null;
    }

    // Get currently logged-in user
    public static User getLoggedInUser() {
        return loggedInUser;
    }

    // Get logged-in user's email
    public static String getLoggedInEmail() {

        if (loggedInUser == null) {
            return null;
        }

        return loggedInUser.getEmail();
    }

    // Get logged-in user's role
    public static String getLoggedInRole() {

        if (loggedInUser == null) {
            return null;
        }

        return loggedInUser.getRole();
    }

    // Check login status
    public static boolean isLoggedIn() {
        return loggedInUser != null;
    }

    // Logout
    public static void logout() {
        loggedInUser = null;
    }

    // Check whether a file exists
    public static boolean fileExists(String fileName) {
        return getFile(fileName).exists();
    }

    // Delete a file
    public static boolean deleteFile(String fileName) {

        File file = getFile(fileName);

        return file.exists() && file.delete();
    }
}
