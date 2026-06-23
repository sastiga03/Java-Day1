package Exercise;

public class BankAccount {
	private double balance=120000;
	public void deposit (double amount) {
		balance=balance+amount;
		System.out.println("Deposited:"+balance);
	}
	public void withdraw(double amount) {
		 if(amount <= balance) {

            balance = balance - amount;

            System.out.println("Withdrawn: " + amount);
        }
        else {

            System.out.println("Insufficient Balance");
        }
	}
	public void balance() {
		System.out.println("Current Balance:"+balance);
	}
	
	public static void main(String[] args) {
		BankAccount acc= new BankAccount();
		acc.deposit(1000);
		acc.balance();
		acc.withdraw(1200);
	}

}
