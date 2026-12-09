// Q9. Student Record File
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Q09_StudentRecordFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try (FileWriter writer = new FileWriter("student_records.txt")) {
            for (int i = 1; i <= 5; i++) {
                System.out.println("\\nEnter details for student " + i + ":");
                System.out.print("Roll Number: ");
                String roll = scanner.nextLine();
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Course: ");
                String course = scanner.nextLine();
                System.out.print("Marks: ");
                String marks = scanner.nextLine();

                writer.write("Roll Number: " + roll + " | Name: " + name
                        + " | Course: " + course + " | Marks: " + marks
                        + System.lineSeparator());
            }
            System.out.println("\\nAll five student records saved successfully.");
        } catch (IOException e) {
            System.out.println("Error writing student records: " + e.getMessage());
            scanner.close();
            return;
        }

        System.out.println("\\nStudent records from file:");
        try (BufferedReader reader = new BufferedReader(
                new FileReader("student_records.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading student records: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
