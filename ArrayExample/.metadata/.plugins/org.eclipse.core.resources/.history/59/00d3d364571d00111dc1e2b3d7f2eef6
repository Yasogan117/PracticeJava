package TwoDimensionalExample;

import java.util.Scanner;

public class MatriceArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Matirx n Number input");
		int n = sc.nextInt();
		int m = sc.nextInt();
		int arr1[][]=new int[n][m];
		int arr2[][]=new int[n][m];
		int arr3[][]=new int[n][m];
		int i,j;
		
		System.out.println("Enter the Array1");
		for(i=0;i<arr1.length;i++) {
			for(j=0;j<arr1.length;j++) {
				arr1[i][j]=sc.nextInt();
			}
		}
		System.out.println("Enter the Array2");
		for(i=0;i<arr2.length;i++) {
			for(j=0;j<arr2.length;j++) {
				arr2[i][j]=sc.nextInt();
				
			}
		}
		for(i=0;i<arr3.length;i++) {
			for( j=0;j<arr3.length;j++) {
				arr3[i][j]=arr1[i][j]+arr2[i][j];
			}
		}
		for(i=0;i<arr1.length;i++) {
			for( j=0;j<arr1.length;j++) {
				System.out.print(arr3[i][j]+" ");
			}
			System.out.println();
		}
	}

}
