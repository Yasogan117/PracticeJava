package Methods;

import java.util.Scanner;

public class FibanocciSeriesMethodExample {
	
	int getFibanocci(int num)
	{
		int first =0;
		int second=1;
		for(int i=0;i<num;i++) {
			int next=first+second;
			first = second;
			second = next;
		}
		return first;
	}
	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Type ur value:");
		int n=sc.nextInt();
		
		FibanocciSeriesMethodExample obj = new FibanocciSeriesMethodExample();
		
	}
}
