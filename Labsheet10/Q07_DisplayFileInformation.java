// Q7. Display File Information
import java.io.File;
import java.util.Scanner;

public class Q07_DisplayFileInformation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter file or directory name/path: ");
        String path = scanner.nextLine();

        File file = new File(path);
        System.out.println("\\nFile exists: " + file.exists());
        System.out.println("File name: " + file.getName());
        System.out.println("Absolute path: " + file.getAbsolutePath());

        if (file.exists()) {
            System.out.println("Size: " + file.length() + " bytes");
        } else {
            System.out.println("Size: Not available (path does not exist)");
        }

        System.out.println("Is a file: " + file.isFile());
        System.out.println("Is a directory: " + file.isDirectory());
        System.out.println("Readable: " + file.canRead());
        System.out.println("Writable: " + file.canWrite());

        scanner.close();
    }
}
