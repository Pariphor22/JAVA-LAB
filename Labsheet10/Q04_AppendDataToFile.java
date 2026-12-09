// Q4. Append Data to an Existing File
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Q04_AppendDataToFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        File file = new File("students.txt");

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter roll number: ");
        String rollNumber = scanner.nextLine();
        System.out.print("Enter marks: ");
        String marks = scanner.nextLine();

        try (FileWriter writer = new FileWriter(file, true)) {
            writer.write("Student Name: " + name + ", Roll Number: " + rollNumber
                    + ", Marks: " + marks + System.lineSeparator());
            System.out.println("Student record appended successfully.");
        } catch (IOException e) {
            System.out.println("Unable to append data: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
