// Q6. Search for a Word in a File
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Q06_SearchWordInFile {
    public static void main(String[] args) {
        File file = new File("notes.txt");

        // Create example notes if the file does not exist.
        if (!file.exists()) {
            try (FileWriter writer = new FileWriter(file)) {
                writer.write("Java makes file handling possible. Java is widely used.\n");
                writer.write("Learning Java requires regular practice.");
            } catch (IOException e) {
                System.out.println("Could not create notes.txt: " + e.getMessage());
                return;
            }
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word to search: ");
        String searchWord = scanner.nextLine().trim();

        if (searchWord.isEmpty() || searchWord.matches(".*\\s+.*")) {
            System.out.println("Please enter one non-empty word.");
            scanner.close();
            return;
        }

        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] words = line.split("\\s+");
                for (String word : words) {
                    String cleanedWord = word.replaceAll("^[^\\\\p{L}\\\\p{N}]+|[^\\\\p{L}\\\\p{N}]+$", "");
                    if (cleanedWord.equalsIgnoreCase(searchWord)) {
                        count++;
                    }
                }
            }

            if (count > 0) {
                System.out.println("Word found. It occurs " + count + " time(s).");
            } else {
                System.out.println("Word not found.");
            }
        } catch (IOException e) {
            System.out.println("Error reading notes.txt: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
