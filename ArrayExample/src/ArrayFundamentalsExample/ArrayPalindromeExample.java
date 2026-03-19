package ArrayFundamentalsExample;

import java.util.Scanner;

class Palindrome{		
	boolean iPalindrome(int num) {
		int temp = num;
		int sum =0;
		int count=0;

	while(num>0) {
		int digit = num%10;
		sum=sum*10+digit;
		num/=10;	
	} 
	return (temp==sum)?true:false;
	
}
}

public class ArrayPalindromeExample {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int nums[]= {112,141,528,222,575};
		int n= nums.length;
		
		Palindrome obj = new Palindrome();
		int count=0;
		for(int i=0;i<n;i++) {
			if(obj.iPalindrome(nums[i])) {
				count++;
			}
			
		}System.out.println("Total"+count+"palindrome number there...");
	}

}
