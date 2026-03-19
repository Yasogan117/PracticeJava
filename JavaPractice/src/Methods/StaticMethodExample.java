package Methods;

import java.util.Scanner;

class NumberProgram{
	static long getFactorial(int num){
		long fact=1;
		for(int i=1;i<=num;i++) {
			fact*=i;
		}
		return fact;
	}
}
public class StaticMethodExample {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(NumberProgram.getFactorial(n));
		
		
	}

}
