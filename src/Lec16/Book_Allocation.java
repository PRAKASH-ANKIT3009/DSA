package Lec16;

public class Book_Allocation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] page = { 12, 34, 67, 90};
		int nos = 2; // number of student
		System.out.println(MinPage(page, nos));
	}
	
	public static int MinPage(int[] page, int nos) {
		int lo = 0; 
		int hi = 0; 
		for(int i = 0; i < page.length; i++) {
			hi += page[i];
		}
		int ans = 0;
		while(lo <= hi) {
			int mid = (lo + hi) / 2;
			if(isitPossible(page, nos, mid) == true) {
				ans = mid;
				hi = mid - 1;
			} else {
				lo = mid + 1;
			}
		}
		return ans;
	}
	
	public static boolean isitPossible(int[] page, int nos, int mid) {
		
		int readPage = 0;
		int student = 1;
		for(int i = 0; i < page.length; i++) {
			if(readPage + page[i] <= mid) {
				readPage += page[i];
			}
			else {
				student++;
				readPage = page[i];
				
			}
			if(student > nos) {
				return false;
			}
		}
		
		return true;
	}

}
