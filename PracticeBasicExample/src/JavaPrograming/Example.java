package JavaPrograming;

import java.util.Scanner;

public class Example {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the row value");
		int n = sc.nextInt();
		System.out.println("Enter the column value");
		int m = sc.nextInt();
	int arr[][] = new int[n][m];
    
	for(int i=0;i<n;i++) {
		for(int j=0;j<m;j++) {
			arr[i][j]=sc.nextInt();
		}
	}
	for(int i=0;i<m;i++) {
		for(int j=0;j<n;j++) {
			System.out.print(arr[j][i]+" ");
		}
		System.out.println();
	}
    }
	}
