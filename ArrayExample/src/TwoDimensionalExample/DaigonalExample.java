package TwoDimensionalExample;

public class DaigonalExample {

	public static void main(String[] args) {
		int arr[][] = {
				{1,2,3},{4,5,6},{7,8,9}
		};
		
		/// SUm of the Array
//		int sum =0;
//		for(int i=0;i<arr.length;i++) {
//			for(int j=0;j<arr.length;j++) {
//				if(arr[i]==arr[j])
//				sum = sum+arr[i][j];
//			}
//		}
//		System.out.println(sum);
//		
		
		
		for (int i=0;i<arr.length;i++) {
			for (int j=0;j<arr.length;j++) {
				if(i<j) 
					System.out.print(arr[i][j]=0);
				else
					System.out.print(arr[i][j]=arr[i][j]);
			}
		}
	}
}
