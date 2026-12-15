// Separated TeachingAssistant into its own file
public class TeachingAssistant extends UniversityPerson implements StipendEarn {
    private final String assignedCourse;
    private double monthlyStipend = 18000.0;

    public TeachingAssistant(String id, String fullName, String assignedCourse) {
        super(id, fullName);
        this.assignedCourse = Validator.requireText(assignedCourse, "Assigned course");
    }

    public String getAssignedCourse() { return assignedCourse; }

    public void setMonthlyStipend(double monthlyStipend) {
        if (!Validator.isNonNegative(monthlyStipend)) {
            throw new IllegalArgumentException("Stipend cannot be negative.");
        }
        this.monthlyStipend = monthlyStipend;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Teaching Assistant " + getFullName() + " assigned to assist " + assignedCourse);
    }

    @Override
    public double computeFee() {
        double grossTuition = (totalUnits * 2800.0) + 6000.0;
        balance = grossTuition - monthlyStipend;
        return balance;
    }

    @Override
    public double getStipend() { return monthlyStipend; }

    @Override
    public void raiseStipend(double percentage) {
        if (!Validator.isValidRate(percentage)) return;
        monthlyStipend += (monthlyStipend * percentage);
        System.out.println("[PAYROLL] Increased TA stipend to PHP " + monthlyStipend);
    }

    @Override
    public void showRecord() {
        System.out.println("=== TA RECORD: " + getFullName() + " (Assisting: " + assignedCourse + ") ===");
        System.out.println("Enrolled: " + courses + " | Net Ledger: PHP " + balance);
    }

    @Override
    public String getSummary() {
        return "[TA] " + getId() + " - " + getFullName() + " (Assisting: " + assignedCourse + ")";
    }
}


