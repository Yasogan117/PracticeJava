package TwoDimensionalExample;

import java.util.Scanner;

public class ArrayGrouping {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the value");
	int n = sc.nextInt();
	System.out.println("Enter the Array value");
	int arr[] = new int[n];
	int GroupA[] = new int[n/2];
	int GroupB[] = new int[n/2];
	int i;
	int ind = 0;
	for(i=0;i<arr.length;i++) {
		arr[i] = sc.nextInt();
	}
	for( i=0;i<arr.length;i++) {
		GroupA [ind] = arr[i];
		ind++;
	}
	System.out.println("Group A:");
	for(i=0;i<GroupA.length;i=i+2) {
		System.out.println(GroupA[i]);
	}
	int index = 0;
	for( i=1;i<arr.length;i++) {
		GroupA [index] = arr[i];
		index++;
	}
	System.out.println("Group B:");
	for(i=1;i<GroupB.length;i++) {
		System.out.println(GroupB[i]);
	}
	
	
	
	
	
	
	
//	for(int i=0;i<arr.length;i++) {
//		if(arr[i]%2==0) {
//			System.out.println("Even number" +arr[i]);
//		}
//	}
//	for(int i=0;i<arr.length;i++) {
//		if(arr[i]%2!=0) {
//			System.out.println("odd number "+arr[i]);
//		}
//	}
	}
}
