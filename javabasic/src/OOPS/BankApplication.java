package OOPS;

	class Accountdetail{
		private long AccNo;
		private String Name;
		private String gender;
		private int age;
		private String ifscCode;
		private long PhoneNumber;
		
		
		public Accountdetail(long AccNo,String Name,String gender,int age,String ifscCode ,long PhoneNumber) {
			super();
		
			this.AccNo = AccNo;
			this.Name = Name;
			this.gender=gender;
			this.age =age;
			this.ifscCode  = ifscCode;
			this.PhoneNumber = PhoneNumber;
			this.PrintResult();
			
		}
			
			
			public long getAccNo() {
				return AccNo;
			}

			public String getName() {
				return Name;
			}

			public String getgender() {
				return gender;
			}

			public int getage() {
				return age;
			}

			public String getifscCode() {
				return ifscCode;
			}
			public long getPhoneNumber() {
				return PhoneNumber;
			}
    public void PrintResult() {
	System.out.println(AccNo+" "+Name+" "+gender+" "+age +" "+ifscCode+" "+PhoneNumber);
}

		
		
		

public class BankApplication {
		public static void main(String[] args) {
			Accountdetail obj = new Accountdetail(547962l, "Ragavan", "Male", 19, "TFDSUIH85SDN", 467525255l);
		
			Accountdetail obj1 = new Accountdetail(547978l, "Gowtham", "Male", 20, "TFDDFIH85SDN", 467525355l);
		}

	}
	}


