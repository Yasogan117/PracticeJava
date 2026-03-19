package ArrayFundamentalsExample;

class Armstrong{
	
	boolean isArmstrong(int num) {
		int temp = num;
		int sum=0;
		int last=0,digit=0;
		
		temp=num;
		while(temp>0) {
			temp=temp/10;
			digit++;
		}
		temp=num;
		while(temp>0) {
			last = temp%10;
			sum += (Math.powExact(last , digit));
			temp=temp/10;
		}
	return(num==sum)? true:false;		
	}
}

public class ArrayArmstrongExample {
	public static void main(String[] args) {
		int arr[] = {153,678,371,90,876};
		int n = arr.length;
		
		Armstrong obj = new Armstrong();
		int count=0;
		for(int i=0;i<n;i++) {
			if(obj.isArmstrong(arr[i])) {
				count++;
			}
		}
		System.out.println("Total count of Armstrong is :"+count);
	}

}
