import java.util.ArrayList;
import java.util.Scanner;


public class UniversityLegacySystem {


    private static final ArrayList<RecordHolder> database = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {


        database.add(new RegularUndergrad("2026-001", "Maria Santos", "BS Information Technology"));
        database.add(new GraduateStudent("2026-002", "Juan Dela Cruz", "AI in Distributed Systems"));
        database.add(new InternationalExchangeStudent("2026-003", "Kenji Takahashi", "Tokyo Tech", "ACTIVE"));
        database.add(new TeachingAssistant("2026-004", "Elena Reyes", "CS101 - Intro to Programming"));
        database.add(new ExternalAuditor("2026-005", "Carlos Mendoza", "Department of Science and Tech"));


        boolean running = true;


        while (running) {
            System.out.println("\n=======================================================");
            System.out.println("   UNIVERSITY ENROLLMENT & BILLING SYSTEM (REFACTORED) ");
            System.out.println("=======================================================");
            System.out.println("1. List All Registered Records");
            System.out.println("2. Register New Person");
            System.out.println("3. Enroll Course");
            System.out.println("4. Assess Tuition / Billing & Apply Grant");
            System.out.println("5. Process Payment");
            System.out.println("6. View Official Record & Check Clearance");
            System.out.println("7. Special Administrative Update");
            System.out.println("0. Exit System");
            System.out.print("Select option: ");


            String choice = scanner.nextLine().trim();


            switch (choice) {
                case "1": listAllRecords(); break;
                case "2": registerNewPerson(); break;
                case "3": enrollCourse(); break;
                case "4": assessBilling(); break;
                case "5": processPayment(); break;
                case "6": viewRecordAndClearance(); break;
                case "7": specialAdminUpdate(); break;
                case "0":
                    running = false;
                    System.out.println("Shutting down University Legacy System...");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }


    private static void listAllRecords() {
        for (int i = 0; i < database.size(); i++) {
            System.out.println(i + ": " + database.get(i).getSummary());
        }
    }


    private static void registerNewPerson() {
        System.out.print("Type (1=Undergrad, 2=Grad, 3=Exchange, 4=TA, 5=Auditor): ");
        String type = scanner.nextLine().trim();


        if (!type.matches("[1-5]")) {
            System.out.println("[ERROR] Unknown type.");
            return;
        }


        String id = Validator.promptText(scanner, "Enter ID: ", "ID");
        String name = Validator.promptText(scanner, "Enter Full Name: ", "Full name");


        try {
            RecordHolder newPerson = null;
            switch (type) {
                case "1":
                    newPerson = new RegularUndergrad(id, name,
                            Validator.promptText(scanner, "Enter Degree Program: ", "Degree program"));
                    break;
                case "2":
                    newPerson = new GraduateStudent(id, name,
                            Validator.promptText(scanner, "Enter Thesis Topic: ", "Thesis topic"));
                    break;
                case "3":
                    String uni = Validator.promptText(scanner, "Enter Home University: ", "Home university");
                    String visa = Validator.promptVisa(scanner);
                    newPerson = new InternationalExchangeStudent(id, name, uni, visa);
                    break;
                case "4":
                    newPerson = new TeachingAssistant(id, name,
                            Validator.promptText(scanner, "Enter Assigned Course to Assist: ", "Assigned course"));
                    break;
                case "5":
                    newPerson = new ExternalAuditor(id, name,
                            Validator.promptText(scanner, "Enter External Organization: ", "Organization"));
                    break;
            }
            newPerson.registerToSystem();
            database.add(newPerson);
        } catch (IllegalArgumentException ex) {
            System.out.println("[ERROR] " + ex.getMessage());
        }
    }


    private static void enrollCourse() {
        RecordHolder entity = selectEntity();
        if (entity == null) return;


        if (!(entity instanceof Enrollable)) {
            System.out.println("[ERROR] Selected record is not eligible for course enrollment.");
            return;
        }
        String code = Validator.promptText(scanner, "Course Code (e.g., IT202): ", "Course code");
        int units = Validator.promptPositiveInt(scanner, "Units: ", "Units");
        ((Enrollable) entity).addCourse(code, units);
    }


    private static void assessBilling() {
        RecordHolder entity = selectEntity();
        if (entity == null) return;


        if (!(entity instanceof Payable)) {
            System.out.println("[ERROR] Selected record does not have a payable account.");
            return;
        }


        Payable payer = (Payable) entity;
        double initialDue = payer.computeFee();
        System.out.println("[ASSESSMENT] Initial Computed Amount: PHP " + initialDue);
        System.out.print("Apply Grant/Discount/Stipend Raise? (y/n): ");


        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            if (entity instanceof GrantEligible) {
                double val = Validator.promptDouble(scanner, "Enter flat research grant in PHP: ",
                        Validator::isNonNegative, "Grant cannot be negative.");
                ((GrantEligible) entity).applyGrant(val);
            } else if (entity instanceof DiscountEligible) {
                double val = Validator.promptDouble(scanner, "Enter discount rate (e.g., 0.20 for 20%): ",
                        r -> r >= 0 && r <= 1, "Rate must be from 0 to 1 (e.g., 0.20 for 20%).");
                ((DiscountEligible) entity).applyDiscount(val);
            } else if (entity instanceof StipendEarn) {
                double val = Validator.promptDouble(scanner, "Enter stipend raise rate (e.g., 0.10 for 10%): ",
                        r -> r >= 0 && r <= 1, "Rate must be from 0 to 1 (e.g., 0.10 for 10%).");
                ((StipendEarn) entity).raiseStipend(val);
            }
            System.out.println("[ASSESSMENT] Updated Amount: PHP " + payer.computeFee());
        }
    }


    private static void processPayment() {
        RecordHolder entity = selectEntity();
        if (entity == null) return;


        if (!(entity instanceof Payable)) {
            System.out.println("[ERROR] Selected record does not accept payments.");
            return;
        }
        double amt = Validator.promptDouble(scanner, "Enter Payment Amount (PHP): ",
                Validator::isPositive, "Payment must be a number above 0.");
        ((Payable) entity).payAmount(amt);
    }


    private static void viewRecordAndClearance() {
        RecordHolder entity = selectEntity();
        if (entity != null) {
            entity.showRecord();
            entity.checkClearance();
        }
    }


    private static void specialAdminUpdate() {
        RecordHolder target = selectEntity();
        if (target == null) return;


        System.out.println("1. Update Thesis Topic (Grad Only)");
        System.out.println("2. Update Visa Status (Exchange Only)");
        System.out.println("3. Update Stipend Amount (TA Only)");
        System.out.print("Select update option: ");
        String sub = scanner.nextLine().trim();


        try {
            switch (sub) {
                case "1":
                    if (!(target instanceof GraduateStudent)) {
                        System.out.println("[ERROR] Selected record is not a Graduate Student.");
                        return;
                    }
                    ((GraduateStudent) target).setThesisTopic(
                            Validator.promptText(scanner, "New Thesis Topic: ", "Thesis topic"));
                    System.out.println("Updated successfully.");
                    break;
                case "2":
                    if (!(target instanceof InternationalExchangeStudent)) {
                        System.out.println("[ERROR] Selected record is not an International Exchange Student.");
                        return;
                    }
                    ((InternationalExchangeStudent) target).setVisaStatus(Validator.promptVisa(scanner));
                    System.out.println("Updated successfully.");
                    break;
                case "3":
                    if (!(target instanceof TeachingAssistant)) {
                        System.out.println("[ERROR] Selected record is not a Teaching Assistant.");
                        return;
                    }
                    double stipend = Validator.promptDouble(scanner, "New Monthly Stipend: ",
                            Validator::isNonNegative, "Stipend cannot be negative.");
                    ((TeachingAssistant) target).setMonthlyStipend(stipend);
                    System.out.println("Updated successfully.");
                    break;
                default:
                    System.out.println("[ERROR] Invalid update option.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }


    private static RecordHolder selectEntity() {
        if (database.isEmpty()) {
            System.out.println("[ERROR] No records in the database.");
            return null;
        }
        System.out.print("Enter Record Index (0 to " + (database.size() - 1) + "): ");
        try {
            int idx = Integer.parseInt(scanner.nextLine().trim());
            if (idx < 0 || idx >= database.size()) {
                System.out.println("[ERROR] Invalid index.");
                return null;
            }
            return database.get(idx);
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Index must be a valid number.");
            return null;
        }
    }
}
