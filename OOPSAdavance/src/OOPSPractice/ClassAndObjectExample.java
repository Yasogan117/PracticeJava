package OOPSPractice;

class Mobile{
	int Proid;
	String model;
	String brand;
	float price;
	String processor;
	int storage;
	String os;
	String cameramafixel;
	String battery;
	int stockcount;
	
	void updatestockcount(int count) {
		this.stockcount = this.stockcount+count;
	}	void printresult() {
		
		System.out.println(Proid+" "+model+" "+brand);
	}
	
	
}



public class ClassAndObjectExample {

	public static void main(String[] args) {
		Mobile obj = new Mobile();
		obj.Proid=1003;
		obj.model="v50";
		obj.brand="vivo";
		obj.printresult();

	}

}
