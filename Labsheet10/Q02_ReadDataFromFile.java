// Q2. Read Data from a File
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Q02_ReadDataFromFile {
    public static void main(String[] args) {
        File file = new File("student.txt");

        if (!file.exists()) {
            System.out.println("Error: student.txt does not exist. Run Q1 first.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            System.out.println("Contents of student.txt:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Unable to read the file: " + e.getMessage());
        }
    }
}
