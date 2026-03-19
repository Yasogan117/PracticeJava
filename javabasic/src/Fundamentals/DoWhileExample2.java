package Fundamentals;

import java.util.Scanner;

public class DoWhileExample2 {
	
	    public static void main(String[] args) {

	        Scanner scan = new Scanner(System.in);
	        int choice;

	        do {
	            System.out.println("1. delivery the food");
	            System.out.println("2. delivery the biscuit");
	            System.out.println("3. delivery the water bottle");
	            System.out.println("4. Exit");

	            System.out.print("Type your choice: ");
	            choice = scan.nextInt();

	            switch (choice) {
	                case 1:
	                    System.out.println("Delivery the food");
	                    break;

	                case 2:
	                    System.out.println("Delivery the biscuit");
	                    break;

	                case 3:
	                    System.out.println("Delivery the water bottle");
	                    break;

	                case 4:
	                    System.out.println("Exiting... Thank you!");
	                    break;

	                default:
	                    System.out.println("No order has been taken");
	            }

	        } while (choice != 4); 

	        scan.close();
	    }
	}



