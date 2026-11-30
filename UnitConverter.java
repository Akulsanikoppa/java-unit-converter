import java.util.Scanner;

public class UnitConverter {

static Scanner sc = new Scanner(System.in);

public static void main(String[] args) {

    int choice;

    do {
        System.out.println("\n================================");
        System.out.println("         UNIT CONVERTER");
        System.out.println("================================");
        System.out.println("1. Length Conversion");
        System.out.println("2. Weight Conversion");
        System.out.println("3. Temperature Conversion");
        System.out.println("4. Exit");
        System.out.println("================================");
        System.out.print("Enter your choice: ");

        choice = sc.nextInt();

        switch (choice) {

            case 1:
                lengthConversion();
                break;

            case 2:
                weightConversion();
                break;

            case 3:
                temperatureConversion();
                break;

            case 4:
                System.out.println("Thank you for using Unit Converter!");
                break;

            default:
                System.out.println("Invalid choice! Try again.");
        }

    } while (choice != 4);

    sc.close();
}

// LENGTH CONVERSION
static void lengthConversion() {

    String[] units = {"mm", "cm", "m", "km"};
    double[] factors = {0.001, 0.01, 1.0, 1000.0};

    System.out.println("\n--- LENGTH CONVERSION ---");
    System.out.println("0. Millimetre (mm)");
    System.out.println("1. Centimetre (cm)");
    System.out.println("2. Metre (m)");
    System.out.println("3. Kilometre (km)");

    System.out.print("Enter value: ");
    double value = sc.nextDouble();

    System.out.print("Choose source unit (0-3): ");
    int from = sc.nextInt();

    System.out.print("Choose target unit (0-3): ");
    int to = sc.nextInt();

    if (from < 0 || from > 3 || to < 0 || to > 3) {
        System.out.println("Invalid unit selection!");
        return;
    }

    double result = value * factors[from] / factors[to];

    System.out.printf("Result: %.4f %s%n", result, units[to]);
}

// WEIGHT CONVERSION
static void weightConversion() {

    String[] units = {"mg", "g", "kg", "tonne"};
    double[] factors = {0.001, 1.0, 1000.0, 1000000.0};

    System.out.println("\n--- WEIGHT CONVERSION ---");
    System.out.println("0. Milligram (mg)");
    System.out.println("1. Gram (g)");
    System.out.println("2. Kilogram (kg)");
    System.out.println("3. Tonne (t)");

    System.out.print("Enter value: ");
    double value = sc.nextDouble();

    System.out.print("Choose source unit (0-3): ");
    int from = sc.nextInt();

    System.out.print("Choose target unit (0-3): ");
    int to = sc.nextInt();

    if (from < 0 || from > 3 || to < 0 || to > 3) {
        System.out.println("Invalid unit selection!");
        return;
    }

    double result = value * factors[from] / factors[to];

    System.out.printf("Result: %.4f %s%n", result, units[to]);
}

// TEMPERATURE CONVERSION
static void temperatureConversion() {

    String[] units = {"Celsius", "Fahrenheit", "Kelvin"};

    System.out.println("\n--- TEMPERATURE CONVERSION ---");
    System.out.println("0. Celsius");
    System.out.println("1. Fahrenheit");
    System.out.println("2. Kelvin");

    System.out.print("Enter value: ");
    double value = sc.nextDouble();

    System.out.print("Choose source unit (0-2): ");
    int from = sc.nextInt();

    System.out.print("Choose target unit (0-2): ");
    int to = sc.nextInt();

    if (from < 0 || from > 2 || to < 0 || to > 2) {
        System.out.println("Invalid unit selection!");
        return;
    }

    double celsius;

    // Convert source to Celsius
    if (from == 0) {
        celsius = value;
    } else if (from == 1) {
        celsius = (value - 32) * 5 / 9;
    } else {
        celsius = value - 273.15;
    }

    // Convert Celsius to target
    double result;

    if (to == 0) {
        result = celsius;
    } else if (to == 1) {
        result = (celsius * 9 / 5) + 32;
    } else {
        result = celsius + 273.15;
    }

    System.out.printf("Result: %.2f %s%n", result, units[to]);
}

}