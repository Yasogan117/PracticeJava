package Methods;

import java.util.Scanner;

public class plaindromeMethodExample {
	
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
	
	public static void main(String[] args0) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value:");
		int n=sc.nextInt();
		
		plaindromeMethodExample obj = new plaindromeMethodExample();
	
		if(obj.isPalindrome(n)) 
			System.out.println("Plaindrome");
			else 
				System.out.println("not Plaindrome");
			
	}

}
