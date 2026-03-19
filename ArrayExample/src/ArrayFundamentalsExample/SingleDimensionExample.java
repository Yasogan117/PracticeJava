package ArrayFundamentalsExample;

import java.util.Scanner;

public class SingleDimensionExample {
	public static void main(String[] args) {
		//Single dimensional Array to 1D array
		Scanner sc = new Scanner(System.in);
		int rollno[] = new int[10];    //array declaration
		
//		rollno[0]=101;
//		rollno[1]=102;
//		rollno[2]=103;
//		rollno[3]=104;
//		rollno[4]=105;
//		rollno[5]=106;
//		rollno[6]=107;
		
		
		for(int i=0;i<5;i++) {
	     rollno[i] =sc.nextInt();
		}
		
		System.out.println(rollno[2]+"\n"+"Govindraj Rollnumber");
	     for(int i=0;i<10;i++) {
		System.out.print("RolloNo: "+rollno[i]+" ");
		}
		
	}
	

}
