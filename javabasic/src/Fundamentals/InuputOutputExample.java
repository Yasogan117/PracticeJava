package Fundamentals;

import java.util.Scanner;

public class InuputOutputExample {
	
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);  //object creation for scanner
		
		int num1 , num2 , result;
		
		System.out.println("Type ur 1st value");
		 num1 = scan.nextInt();
		System.out.println("Type ur 2st value");
		 num2 = scan.nextInt();
		 
		 result = num1+num2;
		 System.out.println("The Addition  is:" +result);
		 
		 result = num1-num2;
		 System.out.println("The subtraction  is:" +result);
		 
		 result = num1*num2;
		 System.out.println("The Multiplication  is:" +result);
		 
		scan.close();
	}
}