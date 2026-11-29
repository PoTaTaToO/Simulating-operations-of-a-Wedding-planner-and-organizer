
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import java.nio.file.Path;
import java.nio.file.Paths;

import java.util.ArrayList;
import java.util.List;

public class BinaryFileManager {

    /*
     * All binary files will use the same project directory.
     * Example:
     * ProjectFolder/data/wedding_events.dat
     */

    private static final String DATA_FOLDER = "data";

    /*
     * Resolve every relative data path from the project
     * working directory instead of depending on different
     * relative locations.
     */
    private static File resolveFile(String fileName) {

        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "File path cannot be empty."
            );
        }

        Path path = Paths.get(fileName);

        if (!path.isAbsolute()) {
            path = Paths.get(
                    System.getProperty("user.dir")
            ).resolve(path);
        }

        return path.normalize().toFile();
    }

    /*
     * Create the parent directory whenever required.
     */
    private static void createParentFolder(File file)
            throws IOException {

        File parent = file.getParentFile();

        if (parent != null && !parent.exists()) {

            boolean created = parent.mkdirs();

            if (!created && !parent.exists()) {
                throw new IOException(
                        "Could not create data folder: "
                                + parent.getAbsolutePath()
                );
            }
        }
    }

    /*
     * Save a single object.
     */
    public static void saveObject(
            String fileName,
            Object object
    ) throws IOException {

        if (object == null) {
            throw new IllegalArgumentException(
                    "Cannot save a null object."
            );
        }

        File file = resolveFile(fileName);

        createParentFolder(file);

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(file)
                     )) {

            output.writeObject(object);
            output.flush();
        }
    }

    /*
     * Load a single object.
     */
    @SuppressWarnings("unchecked")
    public static <T> T loadObject(
            String fileName
    ) throws IOException, ClassNotFoundException {

        File file = resolveFile(fileName);

        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(file)
                     )) {

            return (T) input.readObject();
        }
    }

    /*
     * Save a list of serializable objects.
     */
    public static <T extends Serializable> void saveList(
            String fileName,
            List<T> objects
    ) throws IOException {

        if (objects == null) {
            throw new IllegalArgumentException(
                    "Object list cannot be null."
            );
        }

        File file = resolveFile(fileName);

        createParentFolder(file);

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(file)
                     )) {

            output.writeObject(new ArrayList<>(objects));
            output.flush();
        }
    }

    /*
     * Load a list of objects.
     */
    @SuppressWarnings("unchecked")
    public static <T> List<T> loadList(
            String fileName
    ) throws IOException, ClassNotFoundException {

        File file = resolveFile(fileName);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(file)
                     )) {

            Object object = input.readObject();

            if (object instanceof List<?>) {
                return (List<T>) object;
            }

            return new ArrayList<>();
        }
    }

    /*
     * Check whether a binary file exists.
     */
    public static boolean fileExists(String fileName) {

        return resolveFile(fileName).exists();
    }

    /*
     * Delete a binary file.
     */
    public static boolean deleteFile(String fileName) {

        File file = resolveFile(fileName);

        return file.exists() && file.delete();
    }

    /*
     * Get the absolute path of a data file.
     * Useful for debugging.
     */
    public static String getAbsolutePath(String fileName) {

        return resolveFile(fileName).getAbsolutePath();
    }
}
