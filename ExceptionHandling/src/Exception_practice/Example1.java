package Exception_practice;

public class Example1 {
	public static void main(String[] args) {
		try {
			int a=10;
			int b =0;
			int c = a/b;
			System.out.println(c);
		}
		catch(ArithmeticException e) {
			System.out.print(e);
		}
	}

}
