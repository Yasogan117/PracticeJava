package TwoDimensionalExample;

import java.util.Scanner;

public class ArrayGrouping2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size");
		int n = sc.nextInt();
		System.out.println("Enter the Size value");
		int arr[] = new int[n];
		int GroupA[] = new int[n/2];
		int GroupB[] = new int[n/2];
		int i;
		
		for(i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int ind =0;
		int ind1=0;
		for(i=0;i<arr.length;i++) {
			if(i%2==0) {
				GroupA[ind]=arr[i];
				ind++;
			}
			else  {
				GroupB[ind1]=arr[i];
				ind1++;
			}
		}
		
		System.out.println("GroupA ");
		for(i=0;i<GroupA.length;i++) {
			System.out.println(GroupA[i]);
		}
		System.out.println("GroupB ");
		for(i=0;i<GroupB.length;i++) {
			System.out.println(GroupB[i]);
		}

	}

}
