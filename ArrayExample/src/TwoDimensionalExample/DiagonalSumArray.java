package TwoDimensionalExample;

import java.util.Scanner;

public class DiagonalSumArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value");
		int n = sc.nextInt();
		int m = sc.nextInt();
		int arr[][] = new int[n][m];
		System.out.println("Enter the value Array");
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		int sum =0;
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				if(arr[i]==arr[j])
				sum +=arr[i][j];
				
			}
		}
		
		System.out.print("The Total sum -> :"+ sum);
	}

}
