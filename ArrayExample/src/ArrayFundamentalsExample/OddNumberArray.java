package ArrayFundamentalsExample;

import java.util.Scanner;

public class OddNumberArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value :");
		int n = sc.nextInt();
		int count=0;
		System.out.println("Enter the Array value:");
		int arr[] = new int[n];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2!=0) {
				count++;
			}
		}
		System.out.println("The total odd value is ->"+count);
	}

}
