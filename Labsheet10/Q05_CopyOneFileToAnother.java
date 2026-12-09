// Q5. Copy One File into Another File
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Q05_CopyOneFileToAnother {
    public static void main(String[] args) {
        File source = new File("source.txt");
        File backup = new File("backup.txt");

        // Create a sample source file if it is not present.
        if (!source.exists()) {
            try (FileWriter writer = new FileWriter(source)) {
                writer.write("This is the source file.\n");
                writer.write("Its contents will be copied into backup.txt.");
            } catch (IOException e) {
                System.out.println("Could not create source.txt: " + e.getMessage());
                return;
            }
        }

        try (FileReader reader = new FileReader(source);
             FileWriter writer = new FileWriter(backup)) {
            char[] buffer = new char[1024];
            int charactersRead;

            while ((charactersRead = reader.read(buffer)) != -1) {
                writer.write(buffer, 0, charactersRead);
            }

            System.out.println("File copied successfully from source.txt to backup.txt.");
        } catch (IOException e) {
            System.out.println("File copy failed: " + e.getMessage());
        }
    }
}
