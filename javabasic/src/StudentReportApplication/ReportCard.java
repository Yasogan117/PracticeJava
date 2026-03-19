package StudentReportApplication;

public class ReportCard  {
	private int rollno;
	private String name;
	private int m1;
	private int m2;
	private int m3;
	private int total;
	private float avg;
	private char grade;
	
	public ReportCard(int rollno, String name, int m1, int m2, int m3) {
		super();
		this.rollno = rollno;
		this.name= name;
		this.m1 = m1;
		this.m2 = m2;
		this.m3 = m3;
		
	}

	public int getRollno() {
		return rollno;
	}

	

	public String getname() {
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

	

	public int getTotal() {
		return total;
	}

	

	public float getAvg() {
		return avg;
	}

	

	public char getGrade() {
		return grade;
	}

	
	void calculator() {
		this.total = this.m1+this.m2+this.m3;
		this.avg = this.total/3;
		
	}
	void printresult() {
		System.out.println(rollno+" "+name+" "+m1+" "+m2+" "+m3+" "+total+" "+avg);
	}
	
	

}
