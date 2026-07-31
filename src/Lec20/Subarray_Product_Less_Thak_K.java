package Lec20;

public class Subarray_Product_Less_Thak_K {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr = {10, 5, 2, 6};
		int k = 100;
		System.out.println(Count_of_SubArray(arr, k));
	}
	
	public static int Count_of_SubArray(int []arr, int k) {
		int si = 0;
		int ei = 0;
		int p = 1;
		int ans = 0;
		while(ei < arr.length) {
			// growing
			p *= arr[ei];
			
			// shrinking
			while(p >= k && si <= ei) {
				p /= arr[si];
				si++;
			}
			
			// ans calculate
			ans += (ei - si + 1);
			ei++;
		}
		return ans;
	}
	

}
