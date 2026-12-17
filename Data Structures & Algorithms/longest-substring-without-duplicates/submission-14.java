class Solution {
    public static int lengthOfLongestSubstring(String s) {
        if (s.isEmpty()) return 0;
		Set<Character> uniqueChars = new HashSet<>();
		int i = 0;
		int j = 0;
		
		int maxLengthOfSub = 1;
		while (j <= (s.length() - 1)) {
			char currentChar = s.charAt(j);
			if (!uniqueChars.contains(currentChar)) {
				j++;
				uniqueChars.add(currentChar);
			} else {
				uniqueChars.remove(s.charAt(i));
				i++;
			}

			maxLengthOfSub = Math.max(maxLengthOfSub, (j - i));
		}
		return maxLengthOfSub;
	}
}
