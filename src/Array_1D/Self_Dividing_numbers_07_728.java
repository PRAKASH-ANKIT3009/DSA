package Array_1D;

import java.util.ArrayList;

import java.util.List;

public class Self_Dividing_numbers_07_728 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int left = 82;
		int right = 889;
		
		System.out.println("The list of all the self-dividing numbers in the range : " + selfDividingNumbers(left, right));
	}
	
	public static List<Integer> selfDividingNumbers(int left, int right) {
			
		List<Integer> list = new ArrayList<>();
		for(int num = left; num<= right; num++) {
			int count = 0;
			char[] arr = String.valueOf(num).toCharArray();
			for(int i = 0; i < arr.length; i++) {
				int digit = arr[i] - '0';
				if(digit != 0) {
					if(num % digit == 0) {
						count++;
					}
				}
			}
			if(count == arr.length) {
				list.add(num);
			}
		}
		return list;
	}
	
	
}
