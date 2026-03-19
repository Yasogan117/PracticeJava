package OOPS;

class BillStatement{
	private int bid;
	private String section;
	private String name;
	private int voltage;
	private float payment;
	private double gst;
	private long PhoneNumber;
	public BillStatement(int bid,String section ,String name,int voltage,float payment,double gst,long PhoneNumber) {
		super();
		this. bid= bid;
		this. section = section;
		this. name = name;
		this. voltage = voltage;
		this. payment = payment;
		this. gst = gst;
		this.PhoneNumber = PhoneNumber;
		this.PrintResult();
		
	}
	
	
	public int getbid() {
		return bid;
	}
	public String getsection() {
		return section;
	}
	public String getname() {
		return name;
	}
	public int getvoltage() {
		return voltage;
	}
	public float getpayment() {
		return payment;	
	}
	public double getgst() {
		return gst;
	}
	public  long getPhoneNumber() {
		return PhoneNumber;
	}
	public void PrintResult() {
		System.out.println(bid+" "+section+" "+name+" "+voltage+" "+payment+" "+gst+" "+PhoneNumber);
	}

public class EbBills {
	public static void main(String[] args) { 
	BillStatement bill = new BillStatement(78,"northflow","Ranjith",100,678.00f,34.980f,7895246l);

	BillStatement bill1 = new BillStatement(75,"Southflow","Govind",120,785.00f,45.980f,7895246l);

	
}
}
}
