package Sorting;

public class BubbleSorting {
	public static void main(String[] args) {
		int int nums [] = {6,9,8,2,4,3,5};
		int int size = nums.length;
		int int temp = 0;
		System.out.println("before Sorting");
		for(int num :nums) {
			System.out.println(num+" ");
		}
		
		for(int i=0;i<size;i++) {
			for(int j=0;j<size;j++) {
				if(nums[j] > nums[j+1]) {
				temp = nums[j];
				nums[j] = nums[j+1];
				nums[j+1] = temp;
			}
		}
			for(int num:nums) {
				System.out.println()
			
	}
}
			
			System.out.println();
			System.out.println("After Sorting");
				for(int num:n) {
					System.out.println(num+" ");
				}
	

}
}
