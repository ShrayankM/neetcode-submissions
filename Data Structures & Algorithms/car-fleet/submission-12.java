class Solution {
    	public static int carFleet(int target, int[] position, int[] speed) {
		PriorityQueue<double[]> carMap = new PriorityQueue<>((a, b) -> Double.compare(b[0], a[0]));

		int N = position.length;
		for (int i = 0; i < N; i++) {
			carMap.offer(new double[]{position[i], speed[i]});
		}

		Stack<Double> fleets = new Stack<>();
		while (!carMap.isEmpty()) {
			double [] car = carMap.poll();
			double time = (target - car[0]) / car[1];

			if (fleets.isEmpty()) fleets.push(time);
			else {
				if (time > fleets.peek()) fleets.push(time);
			}
		}
		return fleets.size();
	}
}
