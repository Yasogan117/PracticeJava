package BasicProgram;

import java.util.Scanner;

public class reverseNumber {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int r=0;
		while(n!=0) {
			int digits = n%10;
			r = r*10+digits;
			n = n/10;
			
		}
		System.out.println(r);
	}

}
