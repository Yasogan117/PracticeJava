package OOPS;


class parent{
	int num1 , num2;
	void display() {
		System.out.println("hey all...");
	}
}
class child extends parent{
	void cal() {
		super.num1=10;
		super.num2=20;
		super.display();
	}
}
public class InheritanceExample {
	public static void main(String[] args) {
	child obj = new child();
    obj.cal();
	
	}
}
