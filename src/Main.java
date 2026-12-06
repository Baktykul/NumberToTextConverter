
import java.util.Scanner;

public class Main {

  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    System.out.println("================================");
    System.out.println("     NUMBER TO TEXT CONVERTER");
    System.out.println("================================");
    System.out.println("Convert numbers into Kyrgyz words");
    System.out.println("Range: 0 - 1000000");
    System.out.println();

    System.out.println("1. Enter a number");
    System.out.println("2. Read number from file");
    System.out.print("Choose option: ");

    int choice = scanner.nextInt();

    if (choice == 1) {

      System.out.print("Enter a number: ");

      if (scanner.hasNextLong()) {
        long number = scanner.nextLong();

        if (NumberConverter.validateInput(number)) {
          String result = NumberConverter.convertNumber(number);

          System.out.println();
          System.out.println("Result: " + result);
        } else {
          System.out.println("Error: Number must be between 0 and 1000000.");
        }
      } else {
        System.out.println("Error: Please enter a valid integer.");
      }

    } else if (choice == 2) {

      long number = FileHandler.readInputFile("input.txt");

      if (NumberConverter.validateInput(number)) {

        String result = NumberConverter.convertNumber(number);

        System.out.println("Result: " + result);

        FileHandler.writeOutputFile("output.txt", result);

        System.out.println("Result saved to output.txt");

      } else {
        System.out.println("Invalid number in input.txt");
      }

    } else {
      System.out.println("Invalid option.");
    }

    scanner.close();
  }
}
