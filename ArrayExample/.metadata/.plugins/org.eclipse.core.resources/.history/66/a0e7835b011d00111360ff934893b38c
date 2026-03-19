package ArrayFundamentalsExample;

import java.util.Arrays;
import java.util.Scanner;

public class SmallestAndLargestArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size array");
		int n = sc.nextInt();
		
		System.out.println("Enter the array value :");
		int arr[] = new int[n];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
			
		}
		int min = arr[0];
		int small = arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>min) {
				min=arr[i];
			}
			if(arr[i]<small) {
				small=arr[i];
			}
		}
//		Arrays.sort(arr);
//		System.out.println(Arrays.toString(arr));

		System.out.println("The Largest Number is ->"+ min+" "+"The Smallest Number is ->"+small);
	}


}


