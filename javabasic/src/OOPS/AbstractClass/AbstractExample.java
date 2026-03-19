package OOPS.AbstractClass;


public class AbstractExample {
	
	public static void main(String[] args)
	{
		calculate c = new calculate();
		scentificccalculate s=new scentificccalculate();
		System.out.println("Addition:" + c.add(52, 86));
		System.out.println("Multiplication:"+c.mul(56, 45));
		System.out.println("");
		System.out.println("Addition:" + s.add(52, 86));
		System.out.println("Multiplication:"+s.mul(56, 45));
		System.out.println("Division:"+s.div(100, 23));
	}

}
