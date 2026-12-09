class Solution {
    	public static boolean isValid(String s) {
		Stack<Character> stack = new Stack<>();
		
		int N = s.length();
		for (int i = 0; i < N; i++) {
			char currentChar = s.charAt(i);
			if (currentChar == '(' || currentChar == '[' || currentChar == '{') {
				stack.push(currentChar);
			} else {
                if (stack.isEmpty()) return false;
				char currentTopOfStack = stack.pop();
				if (currentChar == ')' && currentTopOfStack == '(') continue;
				if (currentChar == '}' && currentTopOfStack == '{') continue;
				if (currentChar == ']' && currentTopOfStack == '[') continue;
				
				return false;
			}
		}
		
		return stack.isEmpty();
	}
}
