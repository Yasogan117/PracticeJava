package BasicProgram;

import java.util.Scanner;

public class NivenExample {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the value:");
	int n= sc.nextInt();
	int r=n,digits=0,sum=0;
	while(n>0) {
		digits=n/10;
		sum = sum+digits;
		n=n/10;
		
	}
	if(r%sum==0) {
		System.out.println("Niven");
	}
	else {
		System.out.println("Not Niven");
	}
}
}
 