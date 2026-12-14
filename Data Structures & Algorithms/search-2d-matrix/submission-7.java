class Solution {
    public static boolean searchMatrix(int[][] matrix, int target) {
		int rows = matrix.length;
		int cols = matrix[0].length;

		int i = 0;
		int j = (rows * cols) - 1;

		while (i <= j) {
			int mid = (i + j) / 2;

			int r = (mid / cols);
			int c = (mid % cols);

			if (target == matrix[r][c]) return true;

			if (target < matrix[r][c]) j = mid - 1;
			else                       i = mid + 1;
		}
        return false;
	}
}