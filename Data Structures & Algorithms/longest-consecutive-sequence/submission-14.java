class Solution {
    	public static int longestConsecutive(int[] nums) {

        if (nums.length == 0) return 0;
		Set<Integer> set = new HashSet<>();
		for (int num : nums) {
			set.add(num);
		}

		int maxCons = 1;
		for (int i = 0; i < nums.length; i++) {
			int currentN = nums[i];
			int currentCons = 1;

            if (set.contains(currentN - 1)) continue;

			while (set.contains(currentN + 1)) {
				currentCons++;
				currentN++;
			}

			maxCons = Math.max(maxCons, currentCons);
		}
		return maxCons;
	}
}
