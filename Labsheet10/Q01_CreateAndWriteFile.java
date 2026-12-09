// Q1. Create and Write to a File
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Q01_CreateAndWriteFile {
    public static void main(String[] args) {
        File file = new File("student.txt");

        try (FileWriter writer = new FileWriter(file)) {
            writer.write("Student Name: Aarav Sharma\n");
            writer.write("Roll Number: 101\n");
            writer.write("Course: BCA\n");
            writer.write("Semester: 2\n");

            System.out.println("File created and student data written successfully.");
            System.out.println("File location: " + file.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("An error occurred while creating or writing the file: "
                    + e.getMessage());
        }
    }
}
