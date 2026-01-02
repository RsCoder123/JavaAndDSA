package Exception;

import java.io.FileWriter;
import java.io.IOException;

public class FinallyExample {
    public static void main(String[] args) {
        FileWriter writer = null;
        try {
            writer = new FileWriter("example.txt");
            writer.write("Hello, World!");
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            try {
                if (writer != null) {
                    writer.close();
                }
            } catch (IOException e) {
                System.out.println("Failed to close the writer: " + e.getMessage());
            }
            System.out.println("Finally block executed.");
        }
    }
}

