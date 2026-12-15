// Separated RegularUndergrad into its own file
public class RegularUndergrad extends UniversityPerson implements DiscountEligible {
    private final String program;
    private double discountRate = 0.0;

    public RegularUndergrad(String id, String fullName, String program) {
        super(id, fullName);
        this.program = Validator.requireText(program, "Degree program");
    }

    public String getProgram() { return program; }

    @Override
    protected int getMaxUnits() { return 24; }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Undergrad " + getFullName() + " (" + getId() + ") registered under " + program);
    }

    @Override
    public double computeFee() {
        double ratePerUnit = 1500.0;
        double miscFee = 4500.0;
        double gross = (totalUnits * ratePerUnit) + miscFee;
        balance = gross - (gross * discountRate);
        return balance;
    }

    @Override
    public void applyDiscount(double percentage) {
        if (!Validator.isValidRate(percentage)) return;
        this.discountRate = percentage;
        System.out.println("[GRANT] Applied " + (percentage * 100) + "% discount to " + getFullName());
    }

    @Override
    public void showRecord() {
        System.out.println("=== OFFICIAL RECORD: " + getFullName() + " [" + getId() + "] ===");
        System.out.println("Program: " + program + " | Units: " + totalUnits);
        System.out.println("Courses: " + courses);
        System.out.println("Current Balance: PHP " + balance);
    }

    @Override
    public String getSummary() {
        return "[UNDERGRAD] " + getId() + " - " + getFullName() + " (" + program + ")";
    }
}

