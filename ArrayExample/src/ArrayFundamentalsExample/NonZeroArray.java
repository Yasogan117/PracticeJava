package ArrayFundamentalsExample;

import java.util.Scanner;

public class NonZeroArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value: ");
		int n= sc.nextInt();
		System.out.println("Enter the value: ");
		int arr[] = new int[n];
		
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();
		}
		boolean flag = false;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				flag = true;
				break;
			}
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
			System.out.println(arr[i]+" ");
			}
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==0) {
				System.out.println(arr[i]+" ");
			}
		}
	}

}
