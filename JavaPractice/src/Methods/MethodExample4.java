package Methods;

import java.util.Scanner;

public class MethodExample4 {
	boolean isPalindrome(int num) {
		int sum=0,rem=0,temp;
		temp=num;
		while(num>0) {
			rem = num%10;
			sum = sum*10+rem;
			num=num/10;
		}	
		return (temp==sum)? true:false;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value1:");
		int start=sc.nextInt();
		System.out.println("Enter the value2:");
		int end=sc.nextInt();
		
		MethodExample4 obj = new MethodExample4();
		for(int i=start; i<=end;i++) {
			
			if(obj.isPalindrome(i)) {
				System.out.println(i);
			}
		}
	}

}
