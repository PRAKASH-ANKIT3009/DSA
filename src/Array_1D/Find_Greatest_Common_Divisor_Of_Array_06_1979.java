package Array_1D;

public class Find_Greatest_Common_Divisor_Of_Array_06_1979 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] nums = {7,5,6,8,3};
		
		System.out.println("GCD of both numbers is " + findGCD(nums));
	}
	
	public static int findGCD(int [] nums) {
		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;
		for(int i = 0; i < nums.length; i++) {
			if(nums[i] > max) {
				max = nums[i];
			}
			
			if(nums[i] < min) {
				min = nums[i];
			}
			
		}
		
		int dividend = max;
		int divisor = min;
		
		while(dividend % divisor != 0) {
		    int rem = dividend % divisor;
			dividend = divisor;
			divisor = rem;
		}
		
		return divisor;
	}

}
