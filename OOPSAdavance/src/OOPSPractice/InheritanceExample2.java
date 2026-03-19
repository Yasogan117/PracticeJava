package OOPSPractice;

class A{
	A(int num){
		System.out.println("Parent class Constructor"+num);
	}
}
class B extends A{
	B(int num){
		super(num);
		System.out.println("child class Constructor");
	}
	
}



public class InheritanceExample2 {
	public static void main(String[] args) {
		B obj = new B(10);
	
	}

}
