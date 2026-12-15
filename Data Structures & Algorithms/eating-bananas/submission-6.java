class Solution {
    	public static int minEatingSpeed(int[] piles, int h) {
		int i = 1;
		int j = 1;

		for (int k = 0; k < piles.length; k++) {
			j = Math.max(j, piles[k]);
		}

		int eatingRate = Integer.MAX_VALUE;
		while (i <= j) {
			int currentEatingRate = (i + j) / 2;
			long hours = findHours(piles, h, currentEatingRate);

			if (hours > h) i = currentEatingRate + 1;
			else {
				j = currentEatingRate - 1;
				eatingRate = Math.min(eatingRate, currentEatingRate);
			}
		}
		return eatingRate;
	}

	public static long findHours(int [] piles, int h, int k) {
		long hours = 0;
		for (int i = 0; i < piles.length; i++) {
			hours = hours + (piles[i] / k);
			hours = hours + ((piles[i] % k != 0) ? 1 : 0);
		}
		return hours;
	}
}
