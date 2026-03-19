package Methods;

import java.util.Scanner;

class Arithmetic
 {
	
	 static void add(int a,int b) {
		int result=a+b;
		display(result);
	}
	static void display(int num) {
		System.out.println("the result is "+num);
	}
}
 public class MethodExample6{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value:");
		int a=sc.nextInt();
		System.out.println("Enter the value:");
		int b=sc.nextInt();
		
		Arithmetic obj = new Arithmetic();
		obj.add(a,b);
		
	}

}
