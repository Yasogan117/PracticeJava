package BasicProgram;

import java.util.Scanner;

public class Armstrong {
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the value:");
//		int n = sc.nextInt();
//		int temp = n;
//		int digits =0,last=0,sum=0;
//		
//		temp=n;
//		while(temp>0) {
//			temp=temp/10;
//			digits++;
//		}
//		temp=n;
//		while(temp>0) {
//			last = temp%10;
//			sum+=(Math.powExact(last, digits));
//			temp=temp/10;
//		}
//		if(n==sum) {
//			System.out.println(" ArmStrong");
//		}
//		else {
//			System.out.println(" Not Armstrong");
//		}
//		sc.close();
//		
//	}
//
//}

	public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n;
        int digit = 0, sum = 0,last = 0;
        temp=n;
        while(temp>0) {
        	temp =temp/10;
        	digit++;
        }
        temp=n;
        while(temp>0) {
        	last = temp%10;
        	sum+=(Math.powExact(last,digit));
        	temp=temp/10;
        }
        if(n==sum) {
        	System.out.println("Armstrong");
        }
        else {
        	System.out.println("Not Armstrong");
        }
    }
}