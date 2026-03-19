package Fundamentals;

public class ifelseCondition {
	public static void main(String[]arg) {
	float avrg = 92.00f;
	String grade;
	
	if(avrg>90) {
		grade = "A++";
		System.out.println(grade);
	}
	else if(avrg>80) {
		grade = "A";
		System.out.println(grade);
	}
	else if(avrg>70) {
		grade = "B";
		System.out.println(grade);
	}
	else if(avrg>60) { 
		grade = "C";
		System.out.println(grade);
	}
	else if(avrg>50) { 
		grade = "D";
		System.out.println(grade);
	}
	else {
		grade = "No grade";
		System.out.println(grade);
	}
	
	
	}
}

