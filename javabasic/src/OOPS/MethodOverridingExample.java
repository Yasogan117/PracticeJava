package OOPS;

import java.util.List;


class ProductSerivce{
    List<product> getAllProduct(){
    	
    	//return all product (ex:500 product)
	return null;
}
    List<product>getAllProduct(String gender){

    	
    	//return all male and female product (ex.men product only)
    return null;
    }
    List<product>getAllProduct(float price){
    	
    	//it product above the price product;
        return null;
        }
}
public class MethodOverridingExample {
public static void main(String[] args) {
	ProductSerivce p1 = new ProductSerivce();
	System.out.println(p1.getAllProduct("Male"));
	System.out.println(p1.getAllProduct(456.00f));
	
}
}
