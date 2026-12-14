
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TriangleFileReader {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);
        Scanner fileScanner = null;

        int attempts = 0;

        while (attempts < 3) {

            System.out.print("Enter file name: ");
            String fileName = keyboard.nextLine();

            try {
                fileScanner = new Scanner(new File(fileName));
                break;

            } catch (FileNotFoundException e) {
                attempts++;

                System.out.println("File not found!");

                if (attempts < 3) {
                    System.out.println("Please try again.");
                }
            }
        }

        if (fileScanner == null) {
            System.out.println("Three unsuccessful attempts. Exiting...");
            keyboard.close();
            System.exit(1);
        }

        try {
            if (!fileScanner.hasNextDouble()) {
                throw new Exception("Invalid first number.");
            }
            double a = fileScanner.nextDouble();

            if (!fileScanner.hasNextDouble()) {
                throw new Exception("Invalid second number.");
            }
            double b = fileScanner.nextDouble();

            if (!fileScanner.hasNextDouble()) {
                throw new Exception("Invalid third number.");
            }
            double c = fileScanner.nextDouble();

            if (a <= 0 || b <= 0 || c <= 0 ||
                    a + b <= c || a + c <= b || b + c <= a) {
                throw new Exception("These sides do not form a valid triangle.");
            }

            System.out.println("\nFile contents:");
            System.out.println(a + " " + b + " " + c);

            double perimeter = a + b + c;

            System.out.println("Perimeter = " + perimeter);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            System.exit(1);

        } finally {
            fileScanner.close();
            keyboard.close();
        }
    }
}
