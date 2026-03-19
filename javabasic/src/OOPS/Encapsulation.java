package OOPS;

class StudentReportCard{
	private int rollno;
	private String name;
	private int m1;
	private int m2;
	private int m3;
	private long total;
	private float avg;
	private String grade;
	
	
	public StudentReportCard(int rollno, String name, int m1, int m2, int m3) {
		
		this.rollno = rollno;
		this.name = name;
		this.m1 = m1;
		this.m2 = m2;
		this.m3 = m3;
		this.calcuResult();
		this.PrintResult();
	}

	
	

	public int getRollno() {
		return rollno;
	}

	public String getName() {
		return name;
	}
	
	public int getM1() {
		return m1;
	}
	
	public int getM2() {
		return m2;
	}
	
	public int getM3() {
		return m3;
	}
	
	public void calcuResult()
	{
		this.total = this.m1+this.m2+this.m3;
		this.avg=total/3;
	}
	
	public void PrintResult() {
		System.out.println(rollno+" "+ name+" "+ m1+" "+ m2+" "+ m3);
	}

{
	
}
public class Encapsulation {
	public static void main(String[] args) {
	StudentReportCard obj= new StudentReportCard(107,"ram",89,90,88);
	
	StudentReportCard obj1= new StudentReportCard(108,"Yoga",70,60,78);

	}
}
}

