package JavaPrograming;

import java.util.Scanner;

public class ArraysAcesending {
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
		
		for( i=0;i<GroupA.length;i++) {
			for(int j=0;j<GroupA.length;j++) {
				if(arr[i]<arr[j]) {
					int temp = arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		System.out.println("GroupA Ascending");
		for(i=0;i<GroupA.length;i++) {	
		System.out.println(arr[i]+" ");
		}
		System.out.println("GroupB ");
		for(i=0;i<GroupB.length;i++) {
			System.out.println(GroupB[i]);
		}

	}

}
