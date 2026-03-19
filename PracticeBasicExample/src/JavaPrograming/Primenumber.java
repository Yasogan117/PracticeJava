package JavaPrograming;

import java.util.Scanner;

public class Primenumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value");
	int num= sc.nextInt();
	
	 boolean flag =false;
	 
	 if(num == 0||num == 1) {
		 flag =false;
	 }
		 for(int i=2;i<=num/2;i++)
		 {
				if(num%1==0)
				{
					flag = true;
					break;
				}
		 }
				if(flag) {
					 System.out.println(num+"prime");
				}else {
				 System.out.println(num+"not prime");
			 }
			 }
	}





