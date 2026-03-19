package Fundamentals;

import java.util.Scanner;

public class SwitchExample {
	public static void main(String[] args) {
		
		
		System.out.println("1.delivery the food\n2.delivery the biscuit\n3.delivery the waterbottle");
		int choice;
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type of choice");
		choice = scan.nextInt();
		
		switch(choice) {
		case 1:
			System.out.println("delivery the food");
			break;
			
		case 2:
			System.out.println("delivery the biscuit");
			break;
		
		case 3:
			System.out.println("delivery the waterbottle");
			break;
			
		default:
			System.out.println("No odered been taken");
		
	}

}
}
