package ArrayFundamentalsExample;

class Digit{
	
	int getDigit(int num) {
		int digit=0;
		while(num>0) {
			num= num/10;
			digit ++;
			
		}
		return digit;
	}
}


public class DigitCount {
	public static void main(String[] args) {
		int arr [] = {123,45,56,67};
		int n= arr.length;
		Digit obj = new Digit();
	
		for(int i=0;i<n;i++) {
			int result = obj.getDigit(arr[i]);
			System.out.println(result);
			}
		}
	}


