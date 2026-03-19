package StudentReportApplication;

public class Student {
	
	private int stdid;
	private String name;
	private int age;
	private String gender;
	public Student(int stdid, String name, int age, String gender, int std, char section) {
		super();
		this.stdid = stdid;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.std = std;
		this.section = section;
	}
	private  int std;
	private  char section;
	public int getStdid() {
		return stdid;
	}
	public void setStdid(int stdid) {
		this.stdid = stdid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public int getStd() {
		return std;
	}
	public void setStd(int std) {
		this.std = std;
	}
	public char getSection() {
		return section;
	}
	public void setSection(char section) {
		this.section = section;
	}
	
	
	

}
