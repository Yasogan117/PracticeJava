package JavaPrograming;

import java.util.Scanner;

public class StringExample {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value");
		String s = sc.nextLine();
		
//		if(s.equals("Cding123")) {
//			System.out.println("cODING123");
//		}
//		else if(s.equals("wELCOME@123")) {
//			System.out.println("Welcome@123");
//		}
//		else if(s.equals("ABCxyz")) {
//			System.out.println("abcXYZ");
//		}
//		else if(s.equals("12345")){
//			System.out.println("12345");
//		}
//	}
		switch(s) {
 
		case "Coding123":{
			System.out.println("cODING123");
		}
		case "wELCOME@123": {
			System.out.println("Welcome@123");
		}
		case "ABCxyz": {
			System.out.println("abcXYZ");
		}
		case "12345":{
			System.out.println("12345");
		}
	}
	}

}
