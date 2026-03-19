package ArrayFundamentalsExample;

import java.util.Scanner;

public class EvenNumberArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n = sc.nextInt();
		int arr[] = new int[n];
		int count=0;
		
		System.out.println("Enter the value of array");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				count++;	
			}
			
		}
		System.out.println(count);
	}	
}
