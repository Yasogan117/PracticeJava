
import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n;
        int digit = 0, sum=0,last = 0;
        temp=n;
        while(temp>0) {
        	temp =temp%10;
        	digit++;
        }
        while(temp>0) {
        	last = temp%10;
        	sum+=(Math.powExact(last, digit));
        }
        if(n==sum) {
        	System.out.println("Armstrong");
        }
        else {
        	System.out.println("Not armstrong");
        }
    }
}