package OOPS_Practice;

public class SalaryCalculatorSlip  {
	
public double  netSalarycalculator(Employee e) {
			return e.getBasicpay()+e.getHra()+e.getDa()-e.getDeduction();
		}
	}


