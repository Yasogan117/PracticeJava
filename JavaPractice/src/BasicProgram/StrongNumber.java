package BasicProgram;

import java.util.Scanner;

public class StrongNumber {
public static void main(String[] args)
{
	Scanner sc=  new Scanner(System.in);
	System.out.print("Enter the value:");
	int n = sc.nextInt();
	int temp=n,sum=0,digits;
	
	while(n>0) {
		digits = n%10;
		int fact = 1;
		
	
	for(int i=1;i<=digits;i++) {
		 fact = fact*i;
	}
	
	sum=sum+fact;
	n=n/10;
	}
	if(sum==temp) {
		System.out.println("StrongNumber");
	}
	else {
		System.out.println("Not StrongNumber");
	}
}
}
