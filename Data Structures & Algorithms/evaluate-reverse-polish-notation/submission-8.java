class Solution {
    	public static int evalRPN(String[] tokens) {
		Stack<Integer> stack = new Stack<>();

		for (int i = 0; i < tokens.length; i++) {
			String currentToken = tokens[i];

			try {
				Integer number = Integer.parseInt(currentToken);
				stack.push(number);
			} catch (NumberFormatException e) {
				processOperation(currentToken, stack);
			}
		}
		return stack.pop();
	}

	public static void processOperation(String operator, Stack<Integer> stack) {
		Integer b = stack.pop();
		Integer a = stack.pop();

		Integer result = null;
		if (operator.equals("+")) result = a + b;
		if (operator.equals("-")) result = a - b;
		if (operator.equals("*")) result = a * b;
		if (operator.equals("/")) result = a / b;

		stack.push(result);
	}
}
