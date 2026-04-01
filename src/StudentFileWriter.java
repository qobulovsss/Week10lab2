
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
public class StudentFileWriter {
    public static void main(String[] args) {
        String fileName = "students.txt";
        File file = new File(fileName);

        if (file.exists()) {
            System.out.println("Warning: File " + fileName + " already exists. It will be overwritten.");
        }
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("Ali Karimov 3.85 ComputerScience");
            writer.println("Sarah Chen 3.92 DataScience");
            writer.println("Marcus Wong 3.67 ElectricalEngineering");
            writer.println("Elena Rodriguez 3.74 MechanicalEngineering");
            writer.println("James O'Connor 3.41 Mathematics");

            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}