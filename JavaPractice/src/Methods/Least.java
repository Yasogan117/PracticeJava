package Methods;

import java.util.Scanner;

public class Least {
		public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the value");
	        int a = sc.nextInt();
	        System.out.println("Enter the value");
	        int b = sc.nextInt();
	        
	       if(a<0 || b<0){
	        System.out.println("Invalid input");
	       }
	        else{
	            int max = (a>b)?a:b;
	            while(max%a!=0 || max%b!=0){
	                max++;
	            }
	            System.out.println(max);


	        }
	    }
	

}

