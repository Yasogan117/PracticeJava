package ArrayFundamentalsExample;

import java.util.Scanner;

public class LargestArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size array");
		int n = sc.nextInt();
		
		int arr[] = new int[n];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
			
		}
		int min = arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>min) {
				min=arr[i];
			}
		}
		System.out.println("The Largest Number is :"+ min);
	}

}
