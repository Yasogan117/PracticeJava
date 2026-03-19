package OOPSPractice;

class reportcard{
	
	private int rollno;
	private String name;
	private int m1;
	private int m2;
	private int m3;
	private int total;
	private float avg;
	private String grade;
	
	
	public reportcard(int rollno,String name,int m1,int m2,int m3) {
		super();
		this.rollno=rollno;
		this.name = name;
		this.m1 = m1;
		this.m2=m2;
		this.m3=m3;	
		this.Calculator();
		this.printresult();
		
	}

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getM1() {
		return m1;
	}

	public void setM1(int m1) {
		this.m1 = m1;
	}

	public int getM2() {
		return m2;
	}

	public void setM2(int m2) {
		this.m2 = m2;
	}

	public int getM3() {
		return m3;
	}

	public void setM3(int m3) {
		this.m3 = m3;
	}

	public int getTotal() {
		return total;
	}

	
	public float getAvg() {
		return avg;
	}


	public String getGrade() {
		return grade;
	}

	void Calculator() {
		total = this.m1+this.m2+this.m3;
		avg=total/3;
	
	}
	void printresult() {
		System.out.println(rollno+""+name+""+m1+""+m2+""+m3);
	}
	
	
	
	
	
}
public class EncapuslationExample {
	public static void main(String[] args)
	{
		reportcard obj = new reportcard(10, "Yaso", 80,79, 90);
		
	}

}
