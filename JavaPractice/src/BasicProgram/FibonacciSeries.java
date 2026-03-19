package BasicProgram;

import java.util.Scanner;

public class FibonacciSeries {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the value:");
		int n = sc.nextInt();
		int first=0,second=1;

		
		if(n<2){
			System.out.println("invalid input");
		}
		else if(n==2) {
			System.out.println(first+" \n" +second);
		}
			else {
		for(int i=0;i<n;i++) {
			int next=first+second;
		
			System.out.println(first +" ");		
			first = second;
			second = next;
			
			}
			
			}
		
		
	}

}
