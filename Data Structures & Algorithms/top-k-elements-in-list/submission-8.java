class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> countMap = new HashMap<>();

		for (int num : nums) {
			countMap.put(num, countMap.getOrDefault(num, 0) + 1);
		}
		PriorityQueue<int []> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

		for (Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
			Integer key = entry.getKey();
			Integer value = entry.getValue();

			int [] array = new int []{key, value};
			minHeap.offer(array);
			if (minHeap.size() > k) {
				minHeap.poll();
			}
		}
		
		int [] result = new int [k];
		for (int i = 0; i < k; i++) {
			int [] data = minHeap.poll();
			result[i] = data[0];
		}
        return result;
    }
}
