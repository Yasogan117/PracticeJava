package TwoDimensionalExample;

import java.util.Scanner;

public class MaximunAndMinimun {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("The  value1 ");
		int n = sc.nextInt();
		System.out.println("The  value2 ");
		int m = sc.nextInt();
		
		int arr[][] = new int[n][m];
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		int max =arr[0][0];
		int min = arr[0][0];
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				if(max<arr[i][j])
					max = arr[i][j];
				if(min>arr[i][j])
					min = arr[i][j];
				}
		}
		System.out.println("The maximum value ->"+ max);
		System.out.println("The minimum value ->"+ min);
	}

}
