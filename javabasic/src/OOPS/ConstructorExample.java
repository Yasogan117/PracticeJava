package OOPS;

class Employee{
	int empid;
	String empName;
	int age;
	String gender;
	
	/*Employee()
	{
		System.out.println("object creation....");
	}
	*/
	
	Employee(int empid, String empName , int age , String gender ){
		this.empid = empid;
		this.age=age;
		this.empName = empName;
		this.gender=gender;
		
	}
}


public class ConstructorExample {
	
	public static void main(String[] args) {
		
		Employee e = new Employee(12,"Yasuuhhh",20,"male");
		System.out.println(e.empid+"\n"+e.empName+"\n"+e.age+"\n"+e.gender);
		
	
		
		
	}

}
