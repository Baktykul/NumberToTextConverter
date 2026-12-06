
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileHandler {

    // Read number from input file
    public static long readInputFile(String fileName) {

        try {
            File file = new File(fileName);
            Scanner scanner = new Scanner(file);

            if (scanner.hasNextLong()) {
                long number = scanner.nextLong();
                scanner.close();
                return number;
            }

            scanner.close();

        } catch (IOException e) {
            System.out.println("Error reading input file.");
        }

        return -1;
    }


    // Write result to output file
    public static void writeOutputFile(String fileName, String result) {

        try {
            FileWriter writer = new FileWriter(fileName);

            writer.write(result);

            writer.close();

        } catch (IOException e) {
            System.out.println("Error writing output file.");
        }
    }
}
