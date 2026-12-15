// Separated interface into its own file
public interface Payable {
    double computeFee();
    boolean payAmount(double amount);
    double getBalance();
}


