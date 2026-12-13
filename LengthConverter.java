import java.util.Scanner;

public class LengthConverter {

    public static final double METERS_TO_FEET = 3.28084;
    public static final double KM_TO_MILES = 0.621371;

    public static double metersToFeet(double meters) {
        return meters * METERS_TO_FEET;
    }

    public static double feetToMeters(double feet) {
        return feet / METERS_TO_FEET;
    }

    public static double kmToMiles(double km) {
        return km * KM_TO_MILES;
    }

    public static double milesToKm(double miles) {
        return miles / KM_TO_MILES;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Length Converter - KM & Miles Branch ===");

        System.out.println("=== Length Converter (KM & Miles Feature) ===");
        System.out.println("1. Meters to Feet");
        System.out.println("2. Feet to Meters");
        System.out.println("3. Kilometers to Miles");
        System.out.println("4. Miles to Kilometers");
        System.out.print("Choose an option (1-4): ");

        int choice = scanner.nextInt();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();

        if (choice == 1) {
            System.out.printf("%.4f m = %.4f ft%n", value, metersToFeet(value));
        } else if (choice == 2) {
            System.out.printf("%.4f ft = %.4f m%n", value, feetToMeters(value));
        } else if (choice == 3) {
            System.out.printf("%.4f km = %.4f mi%n", value, kmToMiles(value));
        } else if (choice == 4) {
            System.out.printf("%.4f mi = %.4f km%n", value, milesToKm(value));
        } else {
            System.out.println("Invalid option.");
        }

        scanner.close();
    }
}
