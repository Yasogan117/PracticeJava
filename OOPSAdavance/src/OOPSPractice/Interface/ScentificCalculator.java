package OOPSPractice.Interface;

public interface ScentificCalculator {
	
	public static void main(String[] args) {
		Calculator obj = new Calculator();
		
		System.out.println(obj.add(6, 7)+obj.mul(4, 6)+obj.div(4, 6));
	}

}
