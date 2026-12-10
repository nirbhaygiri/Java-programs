import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileReadWriteDemo {
    public static void main(String[] args) {
        File file = new File("sample.txt");

        // Writing (try-with-resources closes the stream automatically)
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("Hello, File!");
            writer.newLine();
            writer.write("Java can read and write files.");
            System.out.println("Written to: " + file.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }

        // Reading
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            System.out.println("--- File contents ---");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
        }
    }
}
