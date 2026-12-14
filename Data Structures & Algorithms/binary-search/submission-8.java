class Solution {
    public static int search(int[] nums, int target) {
		int N = nums.length;
		int i = 0;
		int j = N - 1;
		
		while (i <= j) {
			int mid = (i + j) / 2;
			if (nums[mid] == target) return mid;
			
			if (nums[mid] > target) j = mid - 1;
			else                    i = mid + 1;
		}
		if (i <= N - 1 && nums[i] == target) return i;
		else return -1;
	}
}
