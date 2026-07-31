package Array_1D;

public class Count_Negative_Number_in_a_Sorted_Matrix_1351 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] grid = { {4,3,2,-1}, {3,2,1,-1}, {1,1,-1,-2}, {-1,-1,-2,-3} };
		
		System.out.println("Number of negative elements are " + countNegatives(grid));
	}
	
	public static int countNegatives(int[][] grid) {
		int count = 0;
		for(int i = 0; i < grid.length; i++) {
			for(int j = 0; j < grid[0].length; j++) {
				if(grid[i][j] < 0) {
					count++;
				}
			}
		}
		
		return count;
	}
	
	

}
