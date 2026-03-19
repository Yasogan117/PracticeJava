package ArrayFundamentalsExample;

import java.util.Scanner;

public class ArrayExample2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the array value :");
		int n=sc.nextInt();
		int arr[] = new int[n];
		int arr1[] = new int[n];
	
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i=i+2) {
		arr1[i] = arr[i];
	}
		System.out.print("Array1 is value => ");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr1[i]+" ");
		}
	}
}
