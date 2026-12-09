// Q3. Count Characters, Words and Lines
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Q03_CountCharactersWordsLines {
    public static void main(String[] args) {
        File file = new File("data.txt");

        // Create sample multi-line content so the program can run independently.
        if (!file.exists()) {
            try (FileWriter writer = new FileWriter(file)) {
                writer.write("Java is a popular programming language.\n");
                writer.write("File handling is an important Java concept.\n");
                writer.write("Practice makes programming easier.");
            } catch (IOException e) {
                System.out.println("Could not create data.txt: " + e.getMessage());
                return;
            }
        }

        int lines = 0;
        int words = 0;
        int characters = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines++;
                characters += line.length(); // Counts spaces, but not line-break characters.
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    words += trimmed.split("\\s+").length;
                }
            }

            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters (including spaces, excluding line breaks): "
                    + characters);
        } catch (IOException e) {
            System.out.println("Error reading data.txt: " + e.getMessage());
        }
    }
}
