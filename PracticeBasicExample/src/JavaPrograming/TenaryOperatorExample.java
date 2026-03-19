package JavaPrograming;

public class TenaryOperatorExample {
 public static void main(String[] args) {
	 // tenary operator
	 //amrk =45;
	 // below 35 --->fail and above 35 pass
	 int mark =45;
	 String result = (mark>0 && mark<35)? "fail":"pass";
	 System.out.println(result);
 }
}
