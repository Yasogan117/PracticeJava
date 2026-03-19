package JavaPrograming.Encapsulation;

public class Employee {
	
	private int empid;
	private String empname;
	private String dep;
	private int age;
	private long phonenumber;
	private double salary;
	
	 public Employee(int empid , String empname , String dep, int age , long phonenumber){
		 super();
	    this.empid = empid;
		this.empname = empname;
		this.dep = dep;
		this.age = age;
		this.phonenumber = phonenumber;
		this.printresult();
		this.display();
	}

	 public int getEmpid() {
		 return empid;
	 }
	 public String getEmpname() {
		 return empname;
	 }

	

	 public String getDep() {
		 return dep;
	 }

	

	 public int getAge() {
		 return age;
	 }

	
	 public long getPhonenumber() {
		 return phonenumber;
	 }
	 

	

}
