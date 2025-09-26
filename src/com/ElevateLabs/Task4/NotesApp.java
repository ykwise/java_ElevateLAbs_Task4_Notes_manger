package com.ElevateLabs.Task4;

import java.util.Scanner;
import java.io.*;

public class NotesApp {
    private static final String FILE_NAME = "notes.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Notes Manager ---");
            System.out.println("1. View all notes");
            System.out.println("2. Add a new note");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    readNotes();
                    break;
                case "2":
                    writeNote(scanner);
                    break;
                case "3":
                    System.out.println("Exiting the application. Goodbye");
                    scanner.close();
                    return; // Exit the main method, which ends the program
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    //  writeNote Method
    private static void writeNote(Scanner scanner) {
        System.out.print("Enter your note: ");
        String note = scanner.nextLine();

        // The 'true' flag enables append mode.
        try (FileWriter writer = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(writer);
             PrintWriter out = new PrintWriter(bw)) {

            out.println(note); // Using println adds a new line automatically
            System.out.println("Note added successfully!");

        } catch (IOException e) {
            System.err.println("Error: Could not write to the file.");
            e.printStackTrace(); // Prints the error details
        }
    }
    
    private static void readNotes() {
        System.out.println("\n--- Your Notes ---");
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            boolean hasNotes = false;
            while ((line = reader.readLine()) != null) {
                System.out.println("- " + line);
                hasNotes = true;
            }
            if (!hasNotes) {
                System.out.println("No notes found. Why not add one?");
            }
        } catch (FileNotFoundException e) {
            
            System.out.println("No notes found. Why not add one?");
        } catch (IOException e) {
            System.err.println("Error: Could not read from the file.");
            e.printStackTrace();
        }
        System.out.println("--------------------");
    }
}
