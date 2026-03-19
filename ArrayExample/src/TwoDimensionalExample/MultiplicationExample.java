package TwoDimensionalExample;

import java.util.Scanner;

public class MultiplicationExample {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value");
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		int m1 = sc.nextInt();
		int m2 = sc.nextInt();
		
		int arr1[][] = new int[n1][m1];
		int arr2[][] = new int[n2][m2];
		int arr3[][] = new int[n1][m2];
		System.out.println("Enter the value Array");
		for(int i=0;i<n1;i++) {
			for(int j=0;j<m1;j++) {
				arr1[i][j] = sc.nextInt();
			}
		}
		System.out.println("Enter the value Array");
		for(int i=0;i<n2;i++) {
			for(int j=0;j<m2;j++) {
				arr2[i][j] = sc.nextInt();
			}
		}
		for(int i=0;i<n1;i++) {
			for(int j=0;j<m1;j++) {
				for(int k=0;k<n1;k++) {
				arr3[i][j] += arr1[i][k]*arr2[k][j];
			}
		}
		}
		for(int i=0;i<n1;i++ ) {
			for(int j=0;j<m2;j++) {
				System.out.print(arr3[i][j]+" ");
			}
			System.out.println();
		}
		
	}

}
