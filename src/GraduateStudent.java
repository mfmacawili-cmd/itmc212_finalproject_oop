// Separated GraduateStudent into its own file
public class GraduateStudent extends UniversityPerson implements GrantEligible {
    private String thesisTopic;
    private double researchGrant = 0.0;

    public GraduateStudent(String id, String fullName, String thesisTopic) {
        super(id, fullName);
        setThesisTopic(thesisTopic);
    }

    public String getThesisTopic() { return thesisTopic; }

    public void setThesisTopic(String thesisTopic) {
        this.thesisTopic = Validator.requireText(thesisTopic, "Thesis topic");
    }

    @Override
    protected int getMaxUnits() { return 12; }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Grad Student " + getFullName() + " (" + getId() + ") | Thesis: " + thesisTopic);
    }

    @Override
    public double computeFee() {
        double ratePerUnit = 2800.0;
        double labAndLibraryFee = 6000.0;
        double gross = (totalUnits * ratePerUnit) + labAndLibraryFee;
        balance = Math.max(0, gross - researchGrant);
        return balance;
    }

    @Override
    public void applyGrant(double flatAmount) {
        if (!Validator.isNonNegative(flatAmount)) {
            System.out.println("[ERROR] Grant cannot be negative.");
            return;
        }
        this.researchGrant = flatAmount;
        System.out.println("[GRANT] Applied research grant of PHP " + flatAmount + " to " + getFullName());
    }

    @Override
    public void showRecord() {
        System.out.println("=== GRADUATE RECORD: " + getFullName() + " [" + getId() + "] ===");
        System.out.println("Thesis: " + thesisTopic + " | Units: " + totalUnits);
        System.out.println("Courses: " + courses);
        System.out.println("Current Balance: PHP " + balance);
    }

    @Override
    public String getSummary() {
        return "[GRAD] " + getId() + " - " + getFullName() + " (Thesis: " + thesisTopic + ")";
    }
}


