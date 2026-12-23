class Solution {
    public static int characterReplacement(String s, int k) {
		int i = 0;
		int maxFrequency = 0;
		Map<Character, Integer> frequencyMap = new HashMap<>();
		int maxLength = 1;

		for (int j = 0; j < s.length(); j++) {
			char currentChar = s.charAt(j);
			frequencyMap.put(currentChar, frequencyMap.getOrDefault(currentChar, 0) + 1);
			maxFrequency = Math.max(maxFrequency, frequencyMap.get(currentChar));

			if ((j - i + 1) - maxFrequency > k) {
				char charAtI = s.charAt(i);
				frequencyMap.put(charAtI, frequencyMap.get(charAtI) - 1);
				i++;
			} else {
				maxLength = Math.max(maxLength, (j - i + 1));
			}
		}
		return maxLength;
	}
}

// AABCAAACKDEFGHI k = 3, 2, 1, 0, 1, 0, 1

// most-frequent (variable -> mF -> A)

// {"A" : 3, "B": 1, "C" : 1, "K" : 1, "D" : 1}

// maxL = 8
