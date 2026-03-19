package OOPSPractice;

class parent{
	int num1, num2;
	int mul(int a,int b) {
		return a*b;
	}
}
class child extends parent{
	void calc() {
		int res = super.mul(56, 8);
		System.out.println("Multiplication :"+res);
	}
}



public class InheritanceExample {
	public static void main(String[] args) {
		child obj = new child();
		obj.calc();
	}

}
