package BasicProgram;
import java.util.Scanner;

public class PrimeNumber {

		public static void main(String[] args) {
			Scanner sc= new Scanner(System.in);
			System.out.println("Enter the value");
			/*
			int n = sc.nextInt();
			int i,count=0;
			
		
			for( i=1;i<=n;i++) {
				if(n%i==0) {
					count++;
				}
			}
		
			if(count==2) {
				System.out.println(" prime number");
			}
			else {
				System.out.println(" not primenumber");
			}
			
		}

	}
		*/
			int num = sc.nextInt();
			boolean flag=false;
			
			if(num==0||num==1) {
			 flag=false;
				
			}
			for(int i=2;i<=num/2;i++) {
				if(num%1==0) {
					flag = true;
					break;
				}
			}
			if(flag) {
				System.out.println(num + "is a primenumber");
			}
			else {
				System.out.println(num + "is not  a primenumber");
			}
		}
}
			



