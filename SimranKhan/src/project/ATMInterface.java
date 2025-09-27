package project;


	import java.util.*;

	public class ATMInterface {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	       
	        String validUser = "user123";
	        String validPass = "pass123";

	        System.out.println("=== Welcome to ATM System ===");
	        
	        int attempts = 3;
	        boolean loggedIn = false;

	        while (attempts > 0) {
	            System.out.print("Enter Username: ");
	            String username = sc.nextLine();
	            System.out.print("Enter Password: ");
	            String password = sc.nextLine();

	            if (username.equals(validUser) && password.equals(validPass)) {
	                loggedIn = true;
	                System.out.println("Login Successful!\n");
	                break;
	            } else {
	                attempts--;
	                System.out.println("Invalid credentials! Attempts left: " + attempts);
	            }
	        }

	        if (!loggedIn) {
	            System.out.println("Too many failed attempts. Exiting...");
	            sc.close();
	            return;
	        }

	        ATM atm = new ATM(1000.0);

	        while (true) {
	            System.out.println("\n=== ATM Menu ===");
	            System.out.println("1. Transaction History");
	            System.out.println("2. Withdraw");
	            System.out.println("3. Deposit");
	            System.out.println("4. Transfer");
	            System.out.println("5. Quit");
	            System.out.print("Enter your choice: ");
	            int choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    atm.showHistory();
	                    break;
	                case 2:
	                    System.out.print("Enter amount to withdraw: ");
	                    double withdrawAmount = sc.nextDouble();
	                    atm.withdraw(withdrawAmount);
	                    break;
	                case 3:
	                    System.out.print("Enter amount to deposit: ");
	                    double depositAmount = sc.nextDouble();
	                    atm.deposit(depositAmount);
	                    break;
	                case 4:
	                    System.out.print("Enter account number to transfer: ");
	                    String accNumber = sc.next();
	                    System.out.print("Enter amount to transfer: ");
	                    double transferAmount = sc.nextDouble();
	                    atm.transfer(transferAmount, accNumber);
	                    break;
	                case 5:
	                    System.out.println("Thank you for using ATM. Goodbye!");
	                    sc.close();
	                    return;
	                default:
	                    System.out.println("Invalid choice! Try again.");
	            }
	        }
	    }
	}

	class ATM {
	    private double balance;
	    private List<String> transactionHistory;

	    public ATM(double initialBalance) {
	        this.balance = initialBalance;
	        this.transactionHistory = new ArrayList<>();
	        transactionHistory.add("Initial Balance: " + initialBalance);
	    }

	    public void showHistory() {
	        System.out.println("\n--- Transaction History ---");
	        for (String record : transactionHistory) {
	            System.out.println(record);
	        }
	        System.out.println("---------------------------");
	    }

	    public void withdraw(double amount) {
	        if (amount <= balance) {
	            balance -= amount;
	            transactionHistory.add("Withdraw: -" + amount + " | Balance: " + balance);
	            System.out.println("Withdrawal of " + amount + " successful.");
	        } else {
	            System.out.println("Insufficient balance!");
	        }
	    }

	    public void deposit(double amount) {
	        balance += amount;
	        transactionHistory.add("Deposit: +" + amount + " | Balance: " + balance);
	        System.out.println("Deposit of " + amount + " successful.");
	    }

	    public void transfer(double amount, String accountNumber) {
	        if (amount <= balance) {
	            balance -= amount;
	            transactionHistory.add("Transfer: -" + amount + " to " + accountNumber + " | Balance: " + balance);
	            System.out.println("Transfer of " + amount + " to account " + accountNumber + " successful.");
	        } else {
	            System.out.println("Insufficient balance!");
	        }
	    }
	}


