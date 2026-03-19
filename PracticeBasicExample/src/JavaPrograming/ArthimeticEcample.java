package JavaPrograming;

import java.util.Scanner;
public class ArthimeticEcample {
	 public static int add(int a , int b) {
		return a+b;
	}
	 public static int sub(int a , int b) {
		
		return a-b;
	}
    public static int mul(int a , int b) {
	
	return a*b;
}
    public static int div(int a , int b) {
	
	return a/b;

    }
	
	public static void main(String a[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value1:");
		int num1 = sc.nextInt();
		System.out.println("Enter the value2:");
		int num2= sc.nextInt();
		
		System.out.println("Enter the operation");
		System.out.println("Addition");
		System.out.println("Subtarction");
		System.out.println("Mutliplication");
		System.out.println("Division");
		
		int choice = sc.nextInt();
		
		switch(choice) {
		
		case 1:
			System.out.println("Addition"+add(num1,num2));
			break;		
		case 2:
			System.out.println("Subtraction"+sub(num1,num2));
			break;
		case 3:
			System.out.println("Multiplication"+mul(num1,num2));
			break;
		case 4:
			System.out.println("Division"+div(num1,num2));
			break;
			default:
				System.out.println("invalid input");
		}
	}
}
