package OOPS_Practice;

public class Employee {

	private int empid;
	private String empName;
	private  String department;
	private String role;
	private  double Basicpay;
	private  double hra;
	private  double da;
	private double deduction;

	
	public Employee(int empid , String empName , String department , String role,double Basicpay,double hra , double da , double deduction) {
		this.empid = empid;
		this.empName = empName;
		this.department = department;
		this.role = role;
		this.Basicpay=Basicpay;
		this.hra = hra;
		this.da = da;
		this.deduction = deduction;
	}

	public int getEmpid() {
		return empid;
	}

	public String getEmpName() {
		return empName;
	}

	public String getDepartment() {
		return department;
	}

	public String getrole() {
		return role;
		
	}

	public double getBasicpay() {
		return Basicpay;
	}


	public double getDa() {
		return da;
	}

	
	public double getDeduction() {
		return deduction;
	}


	public String getRole() {
		return role;
	}

	public double getHra() {
		return hra;
	}
	
}
