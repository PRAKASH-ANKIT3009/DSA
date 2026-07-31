package Array_1D;

public class Richest_Customer_Wealth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] accounts = {{1, 2, 6}, {3, 7, 1}, {5, 8, 5}};
		
		int result = maximumWealth(accounts);
		
		System.out.println("Maximum Weath: " + result);
	}
	
	public static int maximumWealth(int[][] accounts) {
		int maxWealth = 0;
		
		for(int i = 0; i < accounts.length; i++) {
			int sum = 0;
			for(int j = 0; j < accounts[i].length; j++) {
				sum += accounts[i][j];
			}
			
			if(sum > maxWealth) {
				maxWealth = sum;
			}
		}
		return maxWealth;
	}

}
