class Solution {
    	public static boolean checkInclusion(String s1, String s2) {
		int [] s1F = new int [26];
		int [] s2F = new int [26];

        if (s1.length() > s2.length()) return false;

		for (int i = 0; i < s1.length(); i++) {
			s1F[s1.charAt(i) - 'a']++;
		}

		for (int i = 0; i < s1.length(); i++) {
			s2F[s2.charAt(i) - 'a']++;
		}

		int i = 0;
		int j = s1.length() - 1;
		while (j < s2.length()) {
			boolean check = checkIfMatches(s1F, s2F);
			if (check) return true;

			s2F[s2.charAt(i) - 'a']--;
			i++;
			j++;
            if (j >= s2.length()) return false;
			s2F[s2.charAt(j) - 'a']++;
		}
		return false;
	}

	public static boolean checkIfMatches(int [] a, int [] b) {
		for (int i = 0; i < 26; i++) {
			if (a[i] != b[i]) return false;
		}
		return true;
	}
}
