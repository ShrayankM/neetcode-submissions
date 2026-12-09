class Solution {
    	public static String encode(List<String> strs) {
		StringBuilder sb = new StringBuilder();

		for (String str : strs) {
			sb.append(str.length()).append("#").append(str);
		}
		return sb.toString();
	}

	public static List<String> decode(String str) {
		int i = 0;
		List<String> decoded = new ArrayList<>();
		while (i < str.length()) {
			int j = i;
			int number = 0;
			while (str.charAt(j) != '#') {
				number = number * 10;
				number = number + (str.charAt(j) - '0');
				j++;
			}

			j++;
			number = number + j;
			StringBuilder sb = new StringBuilder();
			while (j < number) {
				sb.append(str.charAt(j++));
			}

			decoded.add(sb.toString());
			i = j;
		}
		return decoded;
	}
}