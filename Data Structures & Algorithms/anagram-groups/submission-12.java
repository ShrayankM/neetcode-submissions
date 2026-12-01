class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramMap = new HashMap<>();

        for (String s : strs) {
            int [] counts = new int [26];
            for (int i = 0; i < s.length(); i++) {
                counts[s.charAt(i) - 97]++;
            }

            StringBuilder sb = new StringBuilder();
            for (int c : counts) {
                sb.append("#").append(c);
            }

            String key = sb.toString();
            anagramMap.computeIfAbsent(key, k -> new ArrayList()).add(s);
        }

        List<List<String>> result = new ArrayList();
        result.addAll(anagramMap.values());
        return result;
    }
}