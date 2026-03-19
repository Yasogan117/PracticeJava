package ArrayFundamentalsExample;

import java.util.Scanner;

public class DuplicateArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n = sc.nextInt();
		int arr[] = new int[n];
		
		System.out.println("Enter the va;ue of array");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
	 System.out.println("Enter the Duplicate values");
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.println(arr[i]);
				}
			}
		}
	}

}
