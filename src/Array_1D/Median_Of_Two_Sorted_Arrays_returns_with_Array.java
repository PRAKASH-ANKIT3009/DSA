package Array_1D;

import java.util.Arrays;

public class Median_Of_Two_Sorted_Arrays_returns_with_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] nums1 = {2, 3, 5, 8};
		int [] nums2 = {1, 3, 4, 9, 13};
		
		int[] result = findMedianSortedArrays(nums1, nums2);
		
		System.out.println("Merged Sorted Arrays : " +Arrays.toString(result));
		
		double median;
		
		if(result.length % 2 == 0) {
			
			int mid = result.length / 2;
			
			median = (result[mid - 1] + result[mid]) / 2.0;
		}
		
		else {
			
			median = result[result.length / 2];
		}
		
		System.out.println("Median : " + median);
	}
	
	public static int[] findMedianSortedArrays(int [] nums1, int [] nums2) {
		int[] result = new int[nums1.length + nums2.length];
		
		int i = 0;
		int j = 0;
		int k = 0;
		
		while(i < nums1.length && j < nums2.length) {
		   if(nums1[i] < nums2[j]) {
				result[k] = nums1[i];
				i++;
			}
			else {
				result[k] = nums2[j];
				j++;
			}
		   
			k++;
		}
		
		while(i < nums1.length) {
			result[k] = nums1[i];			
			i++;
			k++;
		}
		
        while(j < nums2.length) {
			result[k] = nums2[j];
			j++;
			k++;
		}
		
		return result;
	}

}
