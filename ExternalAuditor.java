// Separated ExternalAuditor into its own file
public class ExternalAuditor extends UniversityPerson implements DiscountEligible {
    private final String organization;

    public ExternalAuditor(String id, String fullName, String organization) {
        super(id, fullName);
        this.organization = Validator.requireText(organization, "Organization");
    }

    public String getOrganization() { return organization; }

    @Override
    public boolean addCourse(String courseCode, int units) {
        if (!Validator.isValidCourse(courseCode, units)) return false;
        courses.add(courseCode + " [AUDIT]");
        System.out.println("[AUDIT] Added " + courseCode + " to audit list.");
        return true;
    }

    @Override
    protected int unitsOf(String entry) { return 0; }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] External Auditor " + getFullName() + " from " + organization);
    }

    @Override
    public double computeFee() {
        balance = courses.size() * 2000.0;
        return balance;
    }

    @Override
    public void applyDiscount(double percentage) {
        if (!Validator.isValidRate(percentage)) return;
        balance -= (balance * percentage);
        System.out.println("[BILLING] Corporate partner discount applied.");
    }

    @Override
    public void showRecord() {
        System.out.println("=== CERTIFICATE OF ATTENDANCE (NO CREDIT): " + getFullName() + " ===");
        System.out.println("Audited Courses: " + courses);
    }

    @Override
    public void checkClearance() {
        cleared = meetsClearance();
        System.out.println("[CLEARANCE] Library/Campus pass " + (cleared ? "ACTIVE" : "SUSPENDED"));
    }

    @Override
    public String getSummary() {
        return "[AUDITOR] " + getId() + " - " + getFullName() + " (" + organization + ")";
    }
}


