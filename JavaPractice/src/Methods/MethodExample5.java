package Methods;

import java.util.Scanner;

public class MethodExample5 {
   boolean isPrimeNumber(int num) {
	boolean flag = false;
	
	if(num<=1) {
		return false;
	}
	for(int i=2;i<=num/2;i++) {
		if(num%i==0) {
			 flag = false;
		}
	}
	return false;
}


public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the type:");
	int n=sc.nextInt();
	
	MethodExample5 obj =new MethodExample5();
	
	if(obj.isPrimeNumber(n)) {
		System.out.println(n+"Primenumber");
	}else {
		System.out.println(n+"Not primenumber");
	}
}
}
