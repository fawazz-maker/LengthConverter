import java.util.Scanner;

public class LengthConverter {

    public static final double METERS_TO_FEET = 3.28084;

    public static double metersToFeet(double meters) {
        return meters * METERS_TO_FEET;
    }

    public static double feetToMeters(double feet) {
        return feet / METERS_TO_FEET;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Length Converter - Main Branch ===");

        System.out.println("=== Length Converter (v1.0) ===");
        System.out.println("1. Meters to Feet");
        System.out.println("2. Feet to Meters");
        System.out.print("Choose an option (1 or 2): ");

        int choice = scanner.nextInt();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();

        if (choice == 1) {
            System.out.printf("%.4f m = %.4f ft%n", value, metersToFeet(value));
        } else if (choice == 2) {
            System.out.printf("%.4f ft = %.4f m%n", value, feetToMeters(value));
        } else {
            System.out.println("Invalid option.");
        }

        scanner.close();
    }
}
