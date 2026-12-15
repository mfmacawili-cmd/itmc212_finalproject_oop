import java.util.Scanner;
import java.util.function.DoublePredicate;


public class Validator {
    public static String requireText(String value, String label) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " cannot be blank.");
        }
        return value.trim();
    }


    public static String requireVisa(String value) {
        String status = requireText(value, "Visa status").toUpperCase();
        if (!status.equals("ACTIVE") && !status.equals("EXPIRED")) {
            throw new IllegalArgumentException("Visa status must be ACTIVE or EXPIRED.");
        }
        return status;
    }


    public static boolean isValidCourse(String code, int units) {
        if (code == null || code.trim().isEmpty() || units <= 0) {
            System.out.println("[ERROR] Course code is required and units must be above 0.");
            return false;
        }
        return true;
    }


    public static boolean isPositive(double value) {
        return Double.isFinite(value) && value > 0;
    }


    public static boolean isNonNegative(double value) {
        return Double.isFinite(value) && value >= 0;
    }


    public static boolean isValidRate(double rate) {
        if (!(rate >= 0 && rate <= 1)) {
            System.out.println("[ERROR] Rate must be from 0 to 1 (e.g., 0.20 for 20%).");
            return false;
        }
        return true;
    }


    // ==================== INTERACTIVE PROMPTS (NEW) ====================


    // Re-asks until the text is not blank
    public static String promptText(Scanner in, String prompt, String label) {
        while (true) {
            System.out.print(prompt);
            try {
                return requireText(in.nextLine(), label);
            } catch (IllegalArgumentException ex) {
                System.out.println("[ERROR] " + ex.getMessage());
            }
        }
    }


    // Re-asks until visa is ACTIVE or EXPIRED
    public static String promptVisa(Scanner in) {
        while (true) {
            System.out.print("Enter Visa Status (ACTIVE/EXPIRED): ");
            try {
                return requireVisa(in.nextLine());
            } catch (IllegalArgumentException ex) {
                System.out.println("[ERROR] " + ex.getMessage());
            }
        }
    }


    // Re-asks until the input is a whole number above 0
    public static int promptPositiveInt(Scanner in, String prompt, String label) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(in.nextLine().trim());
                if (value > 0) return value;
                System.out.println("[ERROR] " + label + " must be above 0.");
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] " + label + " must be a valid integer.");
            }
        }
    }


    // Re-asks until the input is a number that passes the given rule
    public static double promptDouble(Scanner in, String prompt, DoublePredicate rule, String ruleError) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(in.nextLine().trim());
                if (rule.test(value)) return value;
                System.out.println("[ERROR] " + ruleError);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Please enter a valid number.");
            }
        }
    }
}
