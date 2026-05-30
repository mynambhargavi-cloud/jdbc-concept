package sprint1;
public class Customer {
    private int ConsumerID;
    private int BillNumber;
    private String Title;
    private String CustomerName;
    private String Email;
    private String MobileNumber;
    private String UserID;
    private String Password;
    private String ConfirmPassword;
	Customer(){};
    // Constructor to initialize all fields
    public Customer(int consumerID, int billNumber, String title, String customerName, String email, String mobileNumber, String userID, String password, String confirmPassword) {
        this.ConsumerID = consumerID;
        this.BillNumber = billNumber;
        this.Title = title;
        this.CustomerName = customerName;
        this.Email = email;
        this.MobileNumber = mobileNumber;
        this.UserID = userID;
        this.Password = password;
        this.ConfirmPassword = confirmPassword;
    }
    // Getter and Setter methods for ConsumerID
    public int getConsumerID() {
        return ConsumerID;
    }
    public void setConsumerID(int consumerID) {
        ConsumerID = consumerID;
    }
    // Getter and Setter methods for BillNumber
    public int getBillNumber() {
        return BillNumber;
    }
    public void setBillNumber(int billNumber) {
        BillNumber = billNumber;
    }
    // Getter and Setter methods for Title
    public String getTitle() {
        return Title;
    }
    public void setTitle(String title) {
        Title = title;
    }
    // Getter and Setter methods for CustomerName
    public String getCustomerName() {
        return CustomerName;
    }
    public void setCustomerName(String customerName) {
        CustomerName = customerName;
    }
    // Getter and Setter methods for Email
    public String getEmail() {
        return Email;
    }
    public void setEmail(String email) {
        Email = email;
    }
    // Getter and Setter methods for MobileNumber
    public String getMobileNumber() {
        return MobileNumber;
    }
    public void setMobileNumber(String mobileNumber) {
        MobileNumber = mobileNumber;
    }
    // Getter and Setter methods for UserID
    public String getUserID() {
        return UserID;
    }
    public void setUserID(String userID) {
        UserID = userID;
    }
    // Getter and Setter methods for Password
    public String getPassword() {
        return Password;
    }
    public void setPassword(String password) {
        Password = password;
    }
    // Getter and Setter methods for ConfirmPassword
    public String getConfirmPassword() {
        return ConfirmPassword;
    }
    public void setConfirmPassword(String confirmPassword) {
        ConfirmPassword = confirmPassword;
    }
}
