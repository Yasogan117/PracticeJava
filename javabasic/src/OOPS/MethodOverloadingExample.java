package OOPS;

class Account{
	long accid;
	String name;
	double balance;
	
	void deposit(String upid,float amount)
	{
		this.balance = this.balance+amount;
		System.out.println("amount deposited using Phonepe");
	}
	void deposit(long debitCardNo , float amount)
	{
		this.balance= this.balance+amount;
		System.out.println("Amount deposited through ATM machine");
	}
}



public class MethodOverloadingExample {
  public static void main(String[] args0) {
	  Account a= new Account();
	  a.deposit("hjtgjudro",8465.65f );
	  a.deposit(49849864l,45.54f );
  }
}
