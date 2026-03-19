package BasicProgram;

import java.util.Scanner;

public class PerfectProgram {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the  prefect number");
		int n = sc.nextInt();
		int sum = 0;
		
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				sum+=i;
			}
		}
			if(sum==n&&n!=0) {
				System.out.println("This is prefect number");
			}
			else {
				System.out.println("This is not prefect number");
			}
		}
	}


