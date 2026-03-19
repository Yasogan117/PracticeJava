package OOPS;

class product{
	int proid;
	String proName;
	String brand;
	float price;
	int stockcount;
	
	public product(int proid, String proName,String brand,float price,int stockcount)
	{
		this.proid=proid;
		this.proName= proName;
		this.brand=brand;
		this.price=price;
		this.stockcount=stockcount;
	}
	
}

public class ConstructorExample2 {

	public static void main(String[] args) {
		product p1 = new product(273,"Shirt","zudio",789.00f,20);
		System.out.println(p1.proid +" "+p1.proName+" "+p1.brand+" "+p1.price+" "+p1.stockcount);
		
		

	}
	

}
