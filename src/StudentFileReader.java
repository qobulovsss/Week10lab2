
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class StudentFileReader {
    public static void main(String[] args) {
        String fileName = "students.txt";
        File file = new File(fileName);
        int studentCount = 0;

        try (Scanner scanner = new Scanner(file)) {
            System.out.println("| Name              | GPA  | Major                  |");
            System.out.println("|-------------------|------|------------------------|");
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split(" ");
                if (parts.length >= 3) {
                    String firstName = parts[0];
                    String lastName = parts[1];
                    String name = firstName + " " + lastName;
                    String gpa = parts[2];
                    StringBuilder major = new StringBuilder();
                    for (int i = 3; i < parts.length; i++) {
                        if (i > 3) major.append(" ");
                        major.append(parts[i]);
                    }
                    System.out.printf("| %-15s | %-4s | %-22s |%n",
                            name, gpa, major.toString());
                    studentCount++;
                }
            }
            System.out.println("|-------------------|------|------------------------|");
            System.out.println("Total students: " + studentCount);

        } catch (FileNotFoundException e) {
            System.out.println("Error: File " + fileName + " not found. Please run StudentFileWriter first to create the file.");
        }
    }
}