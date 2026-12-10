class Solution {
    public static int[] dailyTemperatures(int[] temperatures) {
		Stack<int []> stack = new Stack<>();

		int N = temperatures.length;
		int [] result = new int [N];
		for (int i = N - 1; i >= 0; i--) {
			if (stack.isEmpty()) {
				stack.push(new int []{temperatures[i], i});
				result[i] = 0;
			} else {
				while (!stack.isEmpty() && stack.peek()[0] <= temperatures[i]) stack.pop();
				if (stack.isEmpty()) {
					result[i] = 0;
				} else {
					result[i] = stack.peek()[1] - i;
				}
				stack.push(new int []{temperatures[i], i});
			}
		}
		return result;
	}
}