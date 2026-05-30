package sprint1;
import java.util.Scanner;
import java.util.ArrayList;
public class RLS {
  static ArrayList<Customer> customers = new ArrayList<Customer>();
  static ArrayList<Bill> bills = new ArrayList<Bill>();
  public static void main(String[] args) {
    Start();
  }
  public static void Start(){
	  Scanner sc = new Scanner(System.in);
    clrscr();
    System.out.print("Electricity Management System\n[1] Add Customer\n[2] Update Customer\n[3] Display Customer\n[4] Add Bill\n[5] Delete Bill\n[6] Update Bill\n[7] Register Complaint\n[8] Delete Complaint\n[9] Search Complaint\n[0] Exit\n[10] Display Bills\nEnter your choice:");
    switch (sc.nextInt()) {
    case 1:
      addCustomer();
	  Start();
      break;
    case 2:
      updateCustomer();
	  Start();
      break;
	case 3:
      displayCustomer();
	  Start();
      break;
	case 4:
      addBill();
	  Start();
      break;
	case 5:
	  deleteBill();
	  Start();
      break;
	case 6:
	  updateAmountDetails(bills);
	  Start();
	  break;
	case 10:
	  displayBills();
	  Start();
	  break;
	default:
	  break;
	
	
	
    }
  }
  public static void addCustomer() {
    clrscr();
	Customer customer = new Customer();
    Scanner sc = new Scanner(System.in);
    System.out.print("Electricity Management System\n\nEnter Consumer ID: ");
	customer.setConsumerID(sc.nextInt());
    System.out.print("Enter Bill Number: ");
	customer.setBillNumber(sc.nextInt());
    System.out.print("Enter Title: ");
	customer.setTitle(sc.next());
    System.out.print("Enter Customer Name:");
	customer.setCustomerName(sc.next());
    System.out.print("Enter Email:");
	customer.setEmail(sc.next());
	while (true) {
    System.out.print("Enter Mobile number:");
	String mobileNumber = sc.next();
	if (mobileNumber.matches("\\d{10}")) {
            customer.setMobileNumber(mobileNumber);
			break;
        } else {
            System.out.println("Invalid mobile number! Mobile number should be numeric and of length 10.");
        }
	
	}
    System.out.print("Enter User ID:");
	customer.setUserID(sc.next());
    while (true) {

            System.out.print("Enter Password: ");
            customer.setPassword(sc.next());

            System.out.print("Enter Confirm Password: ");
            customer.setConfirmPassword(sc.next());

            if (customer.getPassword().equals(customer.getConfirmPassword())) {
                customers.add(customer);
                System.out.println("Customer added successfully!");
                break;  
            } else {
                System.out.println("Passwords do not match. Please try again.");
            }
        }
		clrscr();
  }
  public static void deleteCustomer() {
    System.out.print("Delete Customer");
	clrscr();
    System.out.print("Enter Consumer ID: ");
    Scanner sc = new Scanner(System.in);
	int custId = sc.nextInt();
	clrscr();
	for(Customer customer:customers){
	if(custId==customer.getConsumerID()){
		customers.remove(customer);
		System.out.print("Customer details are deleted");
		sc.next();
	}}
  }
  public static void updateCustomer() {
	clrscr();
	Scanner sc = new Scanner(System.in);
    System.out.print("Enter Consumer ID: ");
	int custId = sc.nextInt();
	for(Customer customer:customers){
		if(custId==customer.getConsumerID()){
			System.out.println("Email: " + customer.getEmail());
			System.out.print("Enter new Email: ");
			customer.setEmail(sc.next());
		}
	}
  }
  
  public static void displayCustomer() {
	 
    clrscr();
	
	for(Customer customer:customers){
			System.out.println("\nConsumer Details:");
		System.out.println("Consumer id: "+customer.getConsumerID());
        System.out.println("Customer name: " + customer.getCustomerName());
        System.out.println("Mobile number: " + customer.getMobileNumber());
		System.out.println("Email: " + customer.getEmail());
	}
	
  }
  public static void addBill() {
        clrscr();
        Bill bill = new Bill();
        Scanner sc = new Scanner(System.in);
        System.out.print("Electricity Management System\n\nEnter Consumer Number: ");
        bill.setConsumerNumber(sc.nextInt());
        System.out.print("Enter Due Amount: ");
        bill.setDueAmount(sc.nextDouble());
        System.out.print("Enter Payable Amount: ");
        bill.setPayableAmount(sc.nextDouble());
        bills.add(bill);
        
        clrscr();
        
    }
	public static void updateAmountDetails(ArrayList<Bill> bills) {
		clrscr();
        Scanner sc = new Scanner(System.in);
        System.out.print("Electricity Management System\n\nEnter Consumer ID: ");
        int consumerId = sc.nextInt();
        
        for (Bill bill: bills) {
            if (bill.getConsumerNumber() == consumerId) {
                System.out.println("Current Due Amount: " + bill.getDueAmount());
                System.out.println("Current Payable Amount: " + bill.getPayableAmount());
                System.out.print("Enter new Due Amount: ");
                double newDueAmount = sc.nextDouble();
                System.out.print("Enter new Payable Amount: ");
                double newPayableAmount = sc.nextDouble();
                
                bill.setDueAmount(newDueAmount);
                bill.setPayableAmount(newPayableAmount);
                
                System.out.println("\"Bill details are updated successfully\"");
				sc.nextLine();
                return; // Exit the method after updating
            }
        }
        System.out.println("Consumer ID not found.");
    }
	
	public static void deleteBill() {
    System.out.print("Delete Bill");
	clrscr();
    System.out.print("Enter Consumer Number: ");
    Scanner sc = new Scanner(System.in);
	int custId = sc.nextInt();
	clrscr();
	for(Bill bill:bills){
	if(custId==bill.getConsumerNumber()){
		bills.remove(bill)	;
		System.out.print("Bill details are deleted");
		sc.next();
	}}
  }
  
  public static void displayBills() {
    
        
        for (Bill bill : bills) {
            System.out.println("\nBill Details:");
            System.out.println("Consumer Number: " + bill.getConsumerNumber());
            System.out.println("Due Amount: " + bill.getDueAmount());
            System.out.println("Payable Amount: " + bill.getPayableAmount());
            
        }

    }
  
  public static void clrscr() {
    //Clears Screen in java. 
    try {
      if (System.getProperty("os.name").contains("Windows"))
        new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
      Runtime.getRuntime().exec("clear");
    } catch (Exception ex) {}
  }
}

