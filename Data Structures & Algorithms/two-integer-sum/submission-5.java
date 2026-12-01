class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numberMap = new HashMap<>();
        int N = nums.length;

        int [] result = new int [2];

        for (int j = 0; j < N; j++) {
            int findNumber = target - nums[j];
            if (numberMap.containsKey(findNumber)) {
                int i = numberMap.get(findNumber);
                result[0] = i;
                result[1] = j;
                break;
            }
            numberMap.put(nums[j], j);
        }
        return result;
    }
}
