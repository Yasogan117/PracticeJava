package Methods;

import java.util.Scanner;

public class ArmStrongMethodExample {

	boolean isArmstrong(int num) {
		int sum=0,temp=num,digit=0,last=0;
		temp=num;
		while(temp>0) {
			temp= temp/10;
			digit++;
		}	
		temp=num;
		while(temp>0)
		{
			last=temp%10;
			sum+=(Math.powExact(last, digit));
			temp=temp/10;
		}
		return (num==sum)? true:false;
	}
	
	
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Type you value");
			int n=sc.nextInt();
		ArmStrongMethodExample obj = new ArmStrongMethodExample();	
		if(obj.isArmstrong(n)) 
			
			System.out.println("Armstrong");
		
			else 
				System.out.println("not Armstrong");
			
	}	
}


//class Armstrong{
//    public static void main(String[] args)
//    {
//        Scanner sc = new Scanner(System.in);
//        int N=sc.nextInt();
//        int temp=N;
//        int digit=0,sum=0,last=0;
//
//        temp=N;
//        while(temp>0){
//            temp=temp/10;
//            digit++;
//        }
//        temp=N;
//        while(temp>0){
//            last=temp%10;
//            sum += (Math.pow(last,digit));
//            temp=temp/10;
//        }
//        if(N<0){
//            System.out.println("Invalid input");
//        }
//        else if(N==sum){
//            System.out.println("Armstrong number");
//        }
//        else {
//             System.out.println("Not an Armstrong number");
//        }
//
//    }
//}