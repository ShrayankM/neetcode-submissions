class Solution {
    	public static List<List<Integer>> threeSum(int[] nums) {
		Arrays.sort(nums);

		List<List<Integer>> result = new ArrayList<>();
		int N = nums.length;
		Integer previous = null;
		for (int i = 0; i < N; i++) {
			if (previous != null && previous == nums[i]) continue;
			previous = nums[i];

			int left = i + 1;
			int rigt = N - 1;

			while (left < rigt) {
				int currentSum = nums[i] + nums[left] + nums[rigt];
				if (currentSum > 0) rigt--;
				else if (currentSum < 0) left++;
				else {
					result.add(List.of(nums[i], nums[left], nums[rigt]));

					left++;
					rigt--;

					while (left < N && nums[left - 1] == nums[left]) left++;
					while (rigt > 0 && nums[rigt + 1] == nums[rigt]) rigt--;
				}
			}
		}
		return result;
	}
}