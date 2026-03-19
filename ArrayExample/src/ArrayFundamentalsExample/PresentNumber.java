package ArrayFundamentalsExample;

import java.util.Scanner;

public class PresentNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n = sc.nextInt();
		int arr[] = new int[n];
		
		System.out.println("Enter the value of array");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
			System.out.println("Enter the Key");
			int key = sc.nextInt();
			boolean flag = false;
			
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==key) {
				System.out.println(arr[i]+ "is Present");
				flag = true;
				break;
			}
		}
			if(!flag) {
				System.out.println(key+ "is not Present");
				
	}
}
}
