import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileManager {
    private static final String FILE_NAME = "history.txt";

    // Append to file method

        public static void appendToFile(String content) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
        LocalDateTime now = LocalDateTime.now();
        String timestamp = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        writer.write("[" + timestamp + "] " + content);
        writer.newLine();
    } catch (IOException e) {
        System.out.println("Error writing to file: " + e.getMessage());
    }
}

    // Read from file method
    public static void readFromFile() {
        // code goes here
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
        String line;
        System.out.println("\n📜 --- Encryption/Decryption History ---");
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        System.out.println("----------------------------------------");
    } catch (FileNotFoundException e) {
        System.out.println("⚠️ No history found. File doesn't exist yet.");
    } catch (IOException e) {
        System.out.println("❌ Error reading file: " + e.getMessage());
    }
    }
}
