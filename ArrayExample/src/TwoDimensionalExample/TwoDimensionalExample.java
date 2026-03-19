package TwoDimensionalExample;

import java.util.Scanner;

public class TwoDimensionalExample {
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value");
		int arr[][]= new int[3][3];
		int i,j;
		
		for( i=0; i<arr.length;i++) {
			for(j=0;j<arr.length;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		for( i=0; i<arr.length;i++) {
			for(j=0;j<arr.length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
	}

}
}
