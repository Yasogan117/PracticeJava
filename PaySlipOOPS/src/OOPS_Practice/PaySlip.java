package OOPS_Practice;

import java.util.Scanner;

public class PaySlip {
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter the Employee ID :");
		int empid = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter the Employee Name :");
		String empName = sc.nextLine();
		
		System.out.print("Enter the Employee Department :");
		String department = sc.nextLine();
		
		System.out.print("Enter the Employee Role :");
		String role = sc.nextLine();
		
		System.out.print("Enter the Employee BasicPay :");
		double Basicpay = sc.nextDouble();
		
		System.out.print("Enter  HRA:");
		double hra = sc.nextDouble();
		
		System.out.print("Enter DA:");
		double da= sc.nextDouble();
		
		System.out.print("Enter Deduction:");
		double deduction = sc.nextDouble();
		
		Employee obj = new Employee(empid,empName,department,role,Basicpay,hra,da,deduction);
		
		SalaryCalculatorSlip cal = new SalaryCalculatorSlip();
		
		double netSalary = cal.netSalarycalculator(obj);
		
		
		System.out.println("---------EMPLOYEE PALYSLIP----------");
		
		System.out.println("ID :"+obj.getEmpid());
		System.out.println("Name :"+obj.getEmpName());
		System.out.println("Department :"+obj.getDepartment());
		System.out.println("Role :"+obj.getrole());
		System.out.println("BasicSalary :"+obj.getBasicpay());
		System.out.println("HRA :"+obj.getHra());
		System.out.println("DA :"+obj.getDa());
		System.out.println("Deduction"+obj.getDeduction());
		
		System.out.println("--------------------");
		
		System.out.println("NetSalary :"+netSalary);
		
		System.out.println("---------------------");
		
		
		
		
	}

}
