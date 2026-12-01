class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramMap = new HashMap<>();

        for (String s : strs) {
            int [] frequencyMap = new int [26];
            for (int i = 0; i < s.length(); i++) {
                char currentChar = s.charAt(i);
                int asciiValue = currentChar - 97;
                frequencyMap[asciiValue]++;
            }

            StringBuilder keyBuilder = new StringBuilder();
            for (int j = 0; j < 26; j++) {
                keyBuilder.append((char) (97 + j));
                keyBuilder.append(frequencyMap[j]);
            }

            String key = keyBuilder.toString();
            if (anagramMap.containsKey(key)) {
                List<String> currentList = anagramMap.get(key);
                currentList.add(s);
                anagramMap.put(key, currentList);
            } else {
                List<String> currentList = new ArrayList();
                currentList.add(s);
                anagramMap.put(key, currentList);
            }
        }

        List<List<String>> result = new ArrayList();
        result.addAll(anagramMap.values());
        return result;
    }
}