package Method;

import java.util.Scanner;

public class ArmstrongExample {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value");
		int n = sc.nextInt();
		int temp=n;
	   int digits = 0,last=0;
	   double sum=0;
	
	   temp=n;
	while(temp>0) {
		temp=temp/10;
		digits++;
		
	}

	temp=n;
	while(temp>0) {
		last=temp%10;
		sum =sum+(Math.pow(last, digits)) ;
		temp = temp/10;
		
	}
	if(n==sum) {
		System.out.println("Armstrong");
	}
	else {
		System.out.println("not Armstrong");
	}
	sc.close();
}
}
