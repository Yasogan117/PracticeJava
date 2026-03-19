package Fundamentals;

import java.util.Scanner;

public class UnaryOperator {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		/*int a= sc.nextInt();
		
		// int c= a++ is frist store the value and update value;
		// int c= ++a is first update the value and store it;
		int c =a++;
		
		System.out.println(a);
		System.out.println(c);
		*/
		/*
		System.out.println("Enter the value1");
		int a = sc.nextInt();
		System.out.println("Enter the value2");
		int b = sc.nextInt();
		
		int c=a+b+ a++ +b++ + ++a + ++b;
		
		System.out.println(c);
		
		*/
		/*
		int i = 0;
		i = i++ - --i + ++i -i--;
		System.out.println(i);
		*/
		int i = 1, j=2,k=3;
		int m = i-- -j-- -k--;
		System.out.println("a"+i);
		System.out.println("b"+j);
		System.out.println("c"+k);
		System.out.println("a"+m);
		
	}

}
