class Solution {
    public int[] productExceptSelf(int[] nums) {
        int N = nums.length;
        int [] leftPrefix = new int [N];
        int [] rightPrefix = new int [N];

        leftPrefix[0] = 1;
        for (int i = 1; i < N; i++) {
            leftPrefix[i] = leftPrefix[i - 1] * nums[i - 1];
        }

        rightPrefix[N - 1] = 1;
        for (int i = N - 2; i >= 0; i--) {
            rightPrefix[i] = rightPrefix[i + 1] * nums[i + 1];
        }

        int [] result = new int [N];
        for (int i = 0; i < N; i++) {
            result[i] = leftPrefix[i] * rightPrefix[i];
        }

        return result;
    }
}  