package OOPSPractice;

import java.util.Scanner;

class Employee{
	int empid;
	String name;
	String dept;
	
	void printresult() {
		System.out.println(empid+" "+name+" "+dept);
	}
}
public class ClassAndobjectExample2 {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		Employee obj = new Employee();
		
		obj.empid=sc.nextInt();
		sc.nextLine();
		obj.name=sc.nextLine();
		obj.dept =sc.nextLine();
		obj.printresult();
	}

}
