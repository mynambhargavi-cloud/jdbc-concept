package sprint1;
public class Bill {
    private int consumerNumber;
    private double dueAmount;
    private double payableAmount;

    // Constructor
    public Bill(int consumerNumber, double dueAmount, double payableAmount) {
        this.consumerNumber = consumerNumber;
        this.dueAmount = dueAmount;
        this.payableAmount = payableAmount;
    }
	public Bill(){}

    // Getter for consumerNumber
    public int getConsumerNumber() {
        return consumerNumber;
    }

    // Setter for consumerNumber
    public void setConsumerNumber(int consumerNumber) {
        this.consumerNumber = consumerNumber;
    }

    // Getter for dueAmount
    public double getDueAmount() {
        return dueAmount;
    }

    // Setter for dueAmount
    public void setDueAmount(double dueAmount) {
        this.dueAmount = dueAmount;
    }

    // Getter for payableAmount
    public double getPayableAmount() {
        return payableAmount;
    }

    // Setter for payableAmount
    public void setPayableAmount(double payableAmount) {
        this.payableAmount = payableAmount;
    }

    @Override
    public String toString() {
        return "Bill Details:\n" +
                "\nConsumer Number: " + consumerNumber +
                "\nDueAmount: " + dueAmount +
                "\nPayableAmount: " + payableAmount;
    }
}
