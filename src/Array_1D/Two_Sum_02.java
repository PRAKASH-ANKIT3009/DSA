package Array_1D;

import java.util.Arrays;

public class Two_Sum_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] nums = {2, 9, 4, 7, 23, 1, 67};
		int target = 27;
		
		int[] result = twoSum(nums, target);

        if (result.length == 2) {
            System.out.println("Indices: " + Arrays.toString(result));
        } else {
            System.out.println("No solution found.");
        }
	}
	
	public static int[] twoSum(int [] nums, int target) {
		for(int i = 0; i < nums.length; i++) {
			int complement = target -  nums[i];
			for(int j = 0; j < nums.length; j++) {
				if(nums[j] == complement) {
					return new int[] {i, j};
				}
				
			}
		}
		return new int[0];
	}
}
