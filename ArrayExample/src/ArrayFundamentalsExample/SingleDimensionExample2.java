package ArrayFundamentalsExample;

import java.util.Scanner;

public class SingleDimensionExample2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int rollno = sc.nextInt();
		
		int roll[] = new int[rollno];
				
				for(int i=0;i<roll.length;i++) {
				     roll[i] =sc.nextInt();
					}
		for(int i=0;i<roll.length;i++) {
			System.out.println(roll[i]);
	}
	}

}
