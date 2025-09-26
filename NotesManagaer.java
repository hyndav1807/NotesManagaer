import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class NotesManagaer {

    public static void writeNoteToFile(String fileName, String note) {
        try(FileWriter writer = new FileWriter(fileName, true)) {
            writer.write(note + System.lineSeparator());
            System.out.println("Note saved successfully.");
        } catch (IOException e) {
            System.out.println("An error occured while writing the note.");
            e.printStackTrace();
        }
    }

    public static void readNotesFromFile(String fileName) {
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch(IOException e) {
            System.out.println("An error occured while reading the notes.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "notes.txt";

        while(true) {
            System.out.println("\nNotes Manager");
            System.out.println("1. Write a new note");
            System.out.println("2. Read all notes");
            System.out.println("3. Exit");
            System.out.println("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter your note: ");
                    String note = sc.nextLine();
                    writeNoteToFile(fileName, note);
                    break;
                
                case 2:
                    System.out.println("\nAll notes:");
                    readNotesFromFile(fileName);
                    break;
                
                case 3:
                    System.out.println("Exiting the Notes Manager.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
