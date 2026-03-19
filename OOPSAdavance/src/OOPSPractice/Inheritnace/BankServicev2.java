package OOPSPractice.Inheritnace;

public class BankServicev2 extends BankServicev1{
	
	void withdrawl(float amount) {
		if(amount<=balance) {
		balance = balance-amount;
		System.out.println("transaction done....");
		}
		else {
			System.out.println("insufficent Balance....");
		}
	}
	


}



