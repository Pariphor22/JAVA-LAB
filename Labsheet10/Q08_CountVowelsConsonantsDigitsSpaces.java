// Q8. Count Vowels, Consonants, Digits and Spaces
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Q08_CountVowelsConsonantsDigitsSpaces {
    public static void main(String[] args) {
        File file = new File("input.txt");

        // Create sample text if input.txt is not present.
        if (!file.exists()) {
            try (FileWriter writer = new FileWriter(file)) {
                writer.write("Java File Handling 2026 is easy to learn.");
                writer.write(System.lineSeparator());
                writer.write("Practice every day!");
            } catch (IOException e) {
                System.out.println("Could not create input.txt: " + e.getMessage());
                return;
            }
        }

        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;

        try (FileReader reader = new FileReader(file)) {
            int character;
            while ((character = reader.read()) != -1) {
                char ch = (char) character;

                if (Character.isLetter(ch)) {
                    if ("aeiouAEIOU".indexOf(ch) >= 0) {
                        vowels++;
                    } else {
                        consonants++;
                    }
                } else if (Character.isDigit(ch)) {
                    digits++;
                } else if (ch == ' ') {
                    spaces++;
                }
            }

            System.out.println("Vowels: " + vowels);
            System.out.println("Consonants: " + consonants);
            System.out.println("Digits: " + digits);
            System.out.println("Spaces: " + spaces);
        } catch (IOException e) {
            System.out.println("Error reading input.txt: " + e.getMessage());
        }
    }
}
