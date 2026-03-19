package Methods;

import java.util.Scanner;

public class Methodexample3 {
	
	String getDepartmentName(int code ) {
		switch(code)
		{
		case 1:
			return "CSE";
		case 2:
			return "AI&DS";
		case 3:
			return "ECE";
		case 4:
			return "MECH";
		default:
			return "Invalid input";
		}
		
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Type you value:");
		int n = sc.nextInt();
		
		Methodexample3 obj = new Methodexample3();
		System.out.println("Department name is :"+ obj.getDepartmentName(n));

	}
}
