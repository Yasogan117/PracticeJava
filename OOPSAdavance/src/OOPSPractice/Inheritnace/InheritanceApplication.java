package OOPSPractice.Inheritnace;

import java.util.Scanner;

public class InheritanceApplication {
	public static void main(String[] args) {
		BankServicev2 obj = new BankServicev2();
		obj.deposit(1000.0f);
		obj.withdrawl(10000.0f);
		obj.checkbalance();
		
	}

}
