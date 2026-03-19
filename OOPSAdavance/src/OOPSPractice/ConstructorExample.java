package OOPSPractice;

import java.util.Scanner;

class Student{
	int id;
	String name;
	int std;
	
//	Student(){
//		System.out.println("Object Creation...");
//	}
	
	Student(int id,String name,int std){
		this.id=id;
		this.name=name;
		this.std=std;
		
	}
	void printresult() {
		System.out.println(id+"\n"+name+"\n"+std);
	}
	
	
}
public class ConstructorExample {
	public static void main(String[] args) {
		
		Student obj = new Student(12,"yaso",7);
		
		obj.printresult();
		
	    Student obj1 = new Student(105,"yoga",5);
	    obj.printresult();
	}

}
