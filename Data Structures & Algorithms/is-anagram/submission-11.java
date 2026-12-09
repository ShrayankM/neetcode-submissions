class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        int N = s.length();
        int [] freq = new int[26];

        for (int i = 0; i < N; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i < N; i++) {
            freq[t.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) return false;
        }
        return true;
    }
}
