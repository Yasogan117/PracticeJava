package Methods;

public class RecursionExample {
	void display(int count) {
		System.out.println("hello");
		if(count ==5) 
			return;
			
		
		display(count +1);
		}
	
	public static void main(String[] args) {
		RecursionExample obj = new RecursionExample();
		obj.display(1);
	}

}
