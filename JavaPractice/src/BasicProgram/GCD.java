package BasicProgram;

import java.util.Scanner;

public class GCD {
	
	    public static void main(String[] args)
	    {
	        Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();
	        int m = sc.nextInt();
	       
	      

	        if(n<=0|| m<=0)
	        {
	            System.out.println("Invalid input");
	        }
	        else{
	            while(m!=0){
	                int temp = m;
	                m=n%m;
	                m=temp;
	            }
	            System.out.println(m);
	            sc.close();
	        }
	    }
	}


