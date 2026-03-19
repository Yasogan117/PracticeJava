package JavaPrograming;

public class Programs {
 public static void main(String[] args) {
	 
//	 int b=5;
//	int temp=a;
//	a=b;
//	b=temp;
//	
//	System.out.println("A is vale"+a);
//	System.out.println("B is vale"+b);
// }
//}
//int fact = 1;
//for(int i=1;i<=n;i++) {
//	fact*=i;
//	
//}
//System.out.println(fact);
//}
//}
	 int n = 7;
	 boolean flag =false;
	 
	 if(n==0&&n==1) {
		 flag =false;
	 }
	 else {
		 for(int i=2;i<=n/2;i++)
			 {
				if(n%1==0)
				{
					flag = true;
					break;
				}
				if(!flag) {
					 System.out.println(n+"prime");
				}else {
				 System.out.println(n+"not prime");
			 }
			 }
	 }
 }
}
 