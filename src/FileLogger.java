
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
public class FileLogger {
    public static void writeLog(String filename, String message) {
        PrintWriter writer = null;

        try {
            writer = new PrintWriter(new FileWriter(filename, true));
            writer.println("[" + new java.util.Date() + "] " + message);
            writer.flush();
            throw new RuntimeException("Simulated write error");

        } catch (IOException e) {
            System.err.println("Error opening file: " + e.getMessage());
            throw new RuntimeException("Failed to open log file", e);

        } finally {
            if (writer != null) {
                writer.close();
                System.out.println("Logger closed");
            }
        }
    }

    public static void main(String[] args) {
        try {
            writeLog("app.log", "Test log message");
        } catch (RuntimeException e) {
            System.out.println("Error message: " + e.getMessage());
        }
    }
}