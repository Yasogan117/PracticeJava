package OOPSPractice.EBBills;

public class ReportSlip {
	
		private int bid;
		private String section;
		private String name;
		private int voltage;
		private float payment;
		private double gst;
		private long PhoneNumber;
		public ReportSlip(int bid,String section ,String name){
			super();
			this. bid= bid;
			this. section = section;
			this. name = name;
			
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

		

    void Printresult() {
    	
	System.out.print(bid+" "+ section +" "+ name);

}
}
