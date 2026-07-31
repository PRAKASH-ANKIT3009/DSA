package Array_1D;

import java.util.Arrays;

import java.util.ArrayList;

import java.util.List;

public class Sum3_15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] nums = {-1, 0, 1, 2, -1 ,-4};
		
		System.out.println("The list of three sum : " + threeSum(nums));
	}
	
	public static List<List<Integer>> threeSum(int [] nums) {
		
		Arrays.sort(nums);
		
		List<List<Integer>> list = new ArrayList<>();
		
		for(int i = 0; i < nums.length - 2; i++) {
			
			if(i > 0 && nums[i] == nums[i - 1]) {
				continue;
			}
			int fixed = nums[i];
			int n = nums.length;
			int left = i + 1;
			int right = n - 1;
			while(left < right) {
				int sum = fixed + nums[left] + nums[right];
				
				if(sum == 0) {
					List<Integer> triplet = new ArrayList<>(); 
					
					triplet.add(fixed);
					triplet.add(nums[left]);
					triplet.add(nums[right]);
					
					list.add(triplet);
					
					left++;
					right--;
					
					while(left < right && nums[left] == nums[left - 1]) {
						left++;
					}
					
					while(left < right && nums[right] == nums[right + 1]) {
						right--;
					}
				}
				
				else if(sum < 0) {
					left++;
				}
				else {
					right--;
				}
		   }
		}
		return list;
	}

}
