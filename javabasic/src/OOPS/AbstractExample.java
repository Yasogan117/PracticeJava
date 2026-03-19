package OOPS;

abstract class Arithmetic{
	abstract int add(int a, int b);
	abstract int mul(int a ,int b);
}
 class calculate extends Arithmetic{
	int add(int a ,int b) {
	return a+b;
	}
	int mul(int a, int b) {
		
	return a*b;
	}
}
 class scentificccalculate extends Arithmetic{
		int add(int a ,int b) {
		return a+b;
		}
		int mul(int a, int b) {
			
		return a*b;
		}
		
		int div(int a, int b) {
				
			return a%b;
			}
 }

public class AbstractExample {
	
	public static void main(String[] args)
	{
		calculate c = new calculate();
		scentificccalculate s=new scentificccalculate();
		System.out.println("Addition:" + c.add(52, 86));
		System.out.println("Multiplication:"+c.mul(56, 45));
		
		System.out.println("Division:"+s.div(100, 23));
	}

}
