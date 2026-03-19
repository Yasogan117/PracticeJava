package ArrayFundamentalsExample;

import java.util.Scanner;

public class RotateArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 System.out.println("Enter the value");
		 int n = sc.nextInt();
		 System.out.println("Enter the Array");
		 int arr[] = new int[n];
		 for(int i=0;i<arr.length;i++) {
			 arr[i] = sc.nextInt();
		 }
		 int first = arr[0];
		 for(int i=0;i<n-1;i++) {
			 arr[i]=arr[i+1];
		 }
		 arr[n-1]=first;;
		 for(int i=0;i<n;i++) {
			 System.out.println(arr[i]+" ");
		 }
	}

}
