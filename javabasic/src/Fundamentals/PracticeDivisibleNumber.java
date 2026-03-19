package Fundamentals;

import java.util.Scanner;

public class PracticeDivisibleNumber {
public static void main(String[] args) {
	   
	 Scanner sc = new Scanner(System.in);
	 System.out.println("Enter the value:");
	 
	int  num = sc.nextInt();
	if(num%5 == 0&& num%3==0) {
		System.out.println("It is divisible by 3 and 5");
	}
	else {
		System.out.println("not divisible");
	}
   
   
}
}