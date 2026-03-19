package TwoDimensionalExample;

public class TwoDimensionalArray {
	
	static int sumArray(int nums[]) {
		int sum=0;
		for(int i=0;i<nums.length;i++) 
		{
			sum = sum+nums[i];
		}  
	return sum;
}
public static void main(String [] yaso) {
		int arr[] = {12,45,67,89,45,89};
		System.out.println(yaso[0]);
		System.out.print("The total array is :"+ sumArray(arr));
		
		
	}
}
