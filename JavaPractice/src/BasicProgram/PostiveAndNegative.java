package BasicProgram;

import java.util.Scanner;

public class PostiveAndNegative {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value");
		int num = sc.nextInt();
		
	if(num>0) {
		System.out.println("positve");
		}

	else if(num<0) {
		System.out.println("Negative");
	}
	else {
		System.out.println("netural");
	}
	}
}
