package ui;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ReadRequiredInput {
    static Scanner scanner = new Scanner(System.in);
    public static int readIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException ex) {
            return -1;
        }
    }
    public static String readRequiredString(String prompt){
        while(true){
            System.out.println("Enter " + prompt + ": ");
            String response = scanner.nextLine().trim();
            if(!response.isEmpty()){
                return response;
            }
            System.out.println("Value is required. Please try again.");
        }
    }
    public static int readNonNegativeInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(raw);
                if (value < 0) {
                    System.out.println("Value must be >= 0.");
                    continue;
                }
                return value;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }

    public static double readNonNegativeDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(raw);
                if (value < 0) {
                    System.out.println("Value must be >= 0.");
                    continue;
                }
                return value;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    public static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                return LocalDate.parse(raw);
            } catch (DateTimeParseException ex) {
                System.out.println("Invalid date format. Use yyyy-MM-dd.");
            }
        }
    }
    public static boolean readBoolean(String prompt){
        while (true){
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try{
                return Boolean.parseBoolean(raw);
            } catch (Exception ex) {
                System.out.println("Invalid date format. true of false.");
            }
        }
    }
}
