import java.util.Scanner;

public class LengthConverter {

    public static final double METERS_TO_FEET = 3.28084;
    public static final double INCHES_TO_CM = 2.54;

    public static double metersToFeet(double meters) {
        return meters * METERS_TO_FEET;
    }

    public static double feetToMeters(double feet) {
        return feet / METERS_TO_FEET;
    }

    public static double inchesToCentimeters(double inches) {
        return inches * INCHES_TO_CM;
    }

    public static double centimetersToInches(double cm) {
        return cm / INCHES_TO_CM;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Length Converter (v1.0) ===");
            System.out.println("1. Meters to Feet");
            System.out.println("2. Feet to Meters");
            System.out.println("3. Inches to Centimeters");
            System.out.println("4. Centimeters to Inches");
            System.out.println("0. Exit");
            System.out.print("Choose an option (0-4): ");

            int choice = scanner.nextInt();

            if (choice == 0) {
                System.out.println("Exiting Length Converter. Goodbye!");
                break;
            }

            if (choice < 1 || choice > 4) {
                System.out.println("Invalid option. Please try again.");
                continue;
            }

            System.out.print("Enter value: ");
            double value = scanner.nextDouble();

            if (choice == 1) {
                System.out.printf("%.4f m = %.4f ft%n", value, metersToFeet(value));
            } else if (choice == 2) {
                System.out.printf("%.4f ft = %.4f m%n", value, feetToMeters(value));
            } else if (choice == 3) {
                System.out.printf("%.4f in = %.4f cm%n", value, inchesToCentimeters(value));
            } else if (choice == 4) {
                System.out.printf("%.4f cm = %.4f in%n", value, centimetersToInches(value));
            }
        }

        scanner.close();
    }
}
