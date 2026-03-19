package OOPS;

class  blink_v1{
	void verification()
	{
		System.out.print("verification done by email");
	}
}
	class blink_v2 extends blink_v1{
		void verification()
		{
			System.out.println("OTP send in mobile pls chect it");
		}
}

public class MethodOverridingExample2 {
	public static void main(String[] args)
	{
		blink_v1 obj = new blink_v2();   //
		obj.verification();
		
		
	}
	
}

