package TwoDimensionalExample;

import java.util.Scanner;

public class LowerTraingularMatrix {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value");
		int n = sc.nextInt();
		int m = sc.nextInt();
		int arr[][] = new int[n][m];
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0; j<m;j++) {
				arr[i][j]= sc.nextInt();
			}
		}
		
		/// lower Traingular Matrix
//		for(int i=0;i<n;i++) {
//			for(int j=0;j<m;j++) {
//				if(i>=j) 
//					System.out.print(arr[i][j]+" ");
//				else
//					System.out.print(0);
		
		// Upper Traingular Matrix
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				if(i<=j) 
					System.out.print(" "+arr[i][j]);
				else
					System.out.print(0);
			}
			System.out.println( );
		}
	}

}
