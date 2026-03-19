package ArrayFundamentalsExample;

import java.util.Scanner;

public class FrontExample {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 System.out.println("Enter the value");
		 int n = sc.nextInt();
		 System.out.println("Enter the Array");
		 int arr[] = new int[n];
		 for(int i=0;i<arr.length;i++) {
			 arr[i] = sc.nextInt();
		 }
		
		 System.out.println(arr[n-1]);
		 for(int i=0;i<n-1;i++) {
			 System.out.println(arr[i]+" ");
		 }
	}

}


