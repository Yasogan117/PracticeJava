package OOPSPractice.Inheritnace;

public class BankServicev1 {
	
	double balance =8000.0;
	void deposit(float amount) {
		balance = balance+amount;
		System.out.println("Deposited done..");

	}
	
	void withdrawl(float amount) {
		if(amount<=balance) {
		balance = balance-amount;
		System.out.println("transaction done....");
		}
		else {
			System.out.println("insufficent Balance....");
		}
	}
	void checkbalance(){
		System.out.println("Current balance :"+balance);
		
	}


}
