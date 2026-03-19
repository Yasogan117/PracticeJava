package Fundamentals;

import java.util.Scanner;

public class DoWhileLoopExample {
public static void main(String[] args)
{
	Scanner sc = new Scanner (System.in);
	System.out.println("Enter the valu:");
	int i = sc.nextInt();
    do {
    	System.out.println("hello");
       i++;
    }
    while(i<=10);
}
}
