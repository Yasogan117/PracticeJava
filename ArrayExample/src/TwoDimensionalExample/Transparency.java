package TwoDimensionalExample;

import java.util.Scanner;

public class Transparency {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value");
		int n = sc.nextInt();
		int m = sc.nextInt();
		int arr[][] = new int[n][m];
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
			arr[i][j]=sc.nextInt();
		}
		}
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(arr[j][i]);
			}
			System.out.println();
		}
	}

}
