package OOPS;



class A{
	int num1, num2;
	void add()
	{
		
		System.out.println("num1");
	}
}
	class B extends A
	{
		int num3 , num4;
		void sub() 
		{
			super.num1=58;
			System.out.println(super.num1);
		}
		
	}
	class C extends B{
		int num5;
		void mul() {
			super.num2=10;
			System.out.println(super.num2);
		}
	}


public class InheritanceExample2 {
	public static void main(String[] args) {
	C obj = new C();
    obj.mul();
    obj.sub();
	
	}
}
