// Separated abstract base class into its own file
import java.util.ArrayList;

public abstract class UniversityPerson implements Enrollable, Payable, RecordHolder {
    private final String id;
    private final String fullName;
    protected final ArrayList<String> courses = new ArrayList<>();
    protected int totalUnits = 0;
    protected double balance = 0.0;
    protected boolean cleared = false;

    protected UniversityPerson(String id, String fullName) {
        this.id = Validator.requireText(id, "ID");
        this.fullName = Validator.requireText(fullName, "Full name");
    }

    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public boolean isCleared() { return cleared; }

    protected int getMaxUnits() {
        return Integer.MAX_VALUE;
    }

    @Override
    public boolean addCourse(String courseCode, int units) {
        if (!Validator.isValidCourse(courseCode, units)) return false;
        if (units > getMaxUnits() - totalUnits) {
            System.out.println("[ERROR] Max unit load (" + getMaxUnits() + ") exceeded for " + fullName);
            return false;
        }
        courses.add(courseCode + " (" + units + "u)");
        totalUnits += units;
        System.out.println("[ENROLL] Added " + courseCode + " to " + fullName);
        return true;
    }

    protected int unitsOf(String entry) {
        return Integer.parseInt(entry.substring(entry.lastIndexOf('(') + 1, entry.lastIndexOf("u)")));
    }

    @Override
    public boolean removeCourse(String courseCode) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).startsWith(courseCode + " ")) {
                totalUnits -= unitsOf(courses.remove(i));
                System.out.println("[DROP] Dropped " + courseCode + " for " + fullName);
                return true;
            }
        }
        System.out.println("[WARN] Course not found.");
        return false;
    }

    @Override
    public boolean payAmount(double amount) {
        if (!Validator.isPositive(amount)) {
            System.out.println("[ERROR] Invalid payment amount.");
            return false;
        }
        balance -= amount;
        System.out.println("[BILLING] Payment of PHP " + amount + " received. Remaining balance: PHP " + balance);
        return true;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    protected boolean meetsClearance() {
        return balance <= 0;
    }

    protected String holdReason() {
        return "has a balance of PHP " + balance;
    }

    @Override
    public void checkClearance() {
        cleared = meetsClearance();
        if (cleared) {
            System.out.println("[CLEARANCE] " + fullName + " is CLEARED.");
        } else {
            System.out.println("[CLEARANCE] HOLD: " + fullName + " " + holdReason());
        }
    }
}
