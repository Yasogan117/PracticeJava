package Methods;

import java.util.Scanner;

public class DigitCountMethod {
	
		int getDigitCount(int num)
		{
		int digit = 0;
			while(num>0) {
				num = num/10;				
				digit++;
			}
			return digit;
		}
		public static void main(String[] args)
		{
		Scanner sc = new Scanner(System.in);
		int n;
		System.out.println("Type you value");
		 n =sc.nextInt();
		DigitCountMethod obj = new DigitCountMethod();
		
		System.out.println(obj.getDigitCount(n));
		}
	}


