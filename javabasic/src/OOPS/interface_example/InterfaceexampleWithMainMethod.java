package OOPS.interface_example;



public class InterfaceexampleWithMainMethod {
   public static void main(String[] args) {
	   Calculator c = new Calculator();
	   ScientificCalculator s = new ScientificCalculator();
	System.out.println("Addition:" + c.add(52, 86));
	System.out.println("Multiplication:"+c.mul(56, 45));
	System.out.println("");
	System.out.println("Addition:" + s.add(52, 86));
	System.out.println("Multiplication:"+s.mul(56, 45));
	System.out.println("Subtraction:"+s.sub(100, 23));
   }
}
