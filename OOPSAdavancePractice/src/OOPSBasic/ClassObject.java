package OOPSBasic;

class Student{
	
	
	int ID ;
	String name;
	String dep ;
	int age ;
	long ph;
	void bio() {
	
	System.out.println("My rolnumber is "+ID);
	System.out.println("My name is "+name);
	System.out.println("My age is "+age);
	
	
	}
	
}


public class ClassObject {
	public static void main(String[] args) {
		Student obj = new Student();
		obj.ID = 9;
		obj.name ="yaso";
		obj.age=20;
		System.out.println(obj.ID);
		
		
		
	}
	
	

}
