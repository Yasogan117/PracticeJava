package JavaPrograming;

public class DecisionMakingExample {
 public static void main(String[] args) {
	 // if conditons
	 //(1-10)
	 //i-3 --> poor
	 //4-7 ---> fair
	 //8-19 --->good
	 int rating=12;
	  if(rating>=1 && rating<=3) 
		  System.out.println("poor");
	  
	  else if(rating>=4&&rating<=7) 
		  System.out.println("fair");
	  
	  else if(rating>=7&&rating<=10) 
		  System.out.println("good");
	  
	  else 
			 System.out.println("is not valid rating");
	  
	 
 }
}
