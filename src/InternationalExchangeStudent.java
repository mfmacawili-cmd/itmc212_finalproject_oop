// Separated InternationalExchangeStudent into its own file
public class InternationalExchangeStudent extends UniversityPerson implements DiscountEligible {
    private final String homeUniversity;
    private String visaStatus;
    private double discountRate = 0.0;

    public InternationalExchangeStudent(String id, String fullName, String homeUniversity, String visaStatus) {
        super(id, fullName);
        this.homeUniversity = Validator.requireText(homeUniversity, "Home university");
        setVisaStatus(visaStatus);
    }

    public String getHomeUniversity() { return homeUniversity; }

    public void setVisaStatus(String visaStatus) {
        this.visaStatus = Validator.requireVisa(visaStatus);
    }

    @Override
    public boolean addCourse(String courseCode, int units) {
        if (!visaStatus.equals("ACTIVE")) {
            System.out.println("[ERROR] Cannot enroll. Visa is not ACTIVE.");
            return false;
        }
        return super.addCourse(courseCode, units);
    }

    @Override
    protected boolean meetsClearance() {
        return super.meetsClearance() && visaStatus.equals("ACTIVE");
    }

    @Override
    protected String holdReason() {
        return "must check balance (PHP " + balance + ") or visa status (" + visaStatus + ").";
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Exchange Student " + getFullName() + " from " + homeUniversity + " (Visa: " + visaStatus + ")");
    }

    @Override
    public double computeFee() {
        double adminFee = 5000.0;
        double foreignStudentSurcharge = 7500.0;
        balance = adminFee + foreignStudentSurcharge - (foreignStudentSurcharge * discountRate);
        return balance;
    }

    @Override
    public void applyDiscount(double rate) {
        if (!Validator.isValidRate(rate)) return;
        this.discountRate = rate;
        System.out.println("[GRANT] Applied partner MOU discount to surcharge.");
    }

    @Override
    public void showRecord() {
        System.out.println("=== EXCHANGE RECORD: " + getFullName() + " (" + homeUniversity + ") ===");
        System.out.println("Visa: " + visaStatus + " | Courses: " + courses + " | Due: PHP " + balance);
    }

    @Override
    public String getSummary() {
        return "[EXCHANGE] " + getId() + " - " + getFullName() + " (" + homeUniversity + ")";
    }
}


