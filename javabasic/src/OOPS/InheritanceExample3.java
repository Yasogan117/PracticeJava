package OOPS;

class Head
{
	String clg = "Muthayammal";
}

class Child1 extends Head
{
	String clgname = "Enginnering College";
	void print() {
		System.out.println(super.clg+"\n"+this.clgname);
	}
}
class Child2 extends Head
{
	int clgcode = 6217;
	
	void printResult() {
		System.out.println(super.clg+"\n"+this.clgcode);
	}
}

public class InheritanceExample3 {
	public static void main(String[] args)
	{
		Child1 c = new Child1();
		Child2 c1= new Child2();
		c.print();
		c1.printResult();
	}

}
