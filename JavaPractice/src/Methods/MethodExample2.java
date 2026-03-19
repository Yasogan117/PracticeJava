package Methods;

import java.util.Scanner;

public class MethodExample2 {
	
	String getOrderStatus(String input)
	{
		switch(input)
		{
		case"PLACED":
			return "Ordred is confirmed";
		case "PREPARED":
			return "Food is preparing";
		case "OUTOFDELIVERY":
			return "On the way..";
		case "DELIVERD":
			return "Deliverd Succcesfully..";
		default:
			return "invalid input";
		
		}
	}	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Type you value:");
		String inp = sc.nextLine();
		
		MethodExample2 obj = new MethodExample2();
		System.out.println("Order status is :"+obj.getOrderStatus(inp));
		
	}

}
