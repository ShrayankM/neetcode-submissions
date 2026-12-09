class Solution {
    	public boolean isValidSudoku(char[][] board) {
		Map<Integer, Set<Character>> rowMap = new HashMap<>();
		Map<Integer, Set<Character>> colMap = new HashMap<>();
		Map<Integer, Set<Character>> squMap = new HashMap<>();

		// row-traverse
		for (int i = 0; i < 9; i++) {
			rowMap.put(i, new HashSet<>());
			for (int j = 0; j < 9; j++) {
				if (board[i][j] == '.') continue;
				if (rowMap.get(i).contains(board[i][j])) return false;
				rowMap.get(i).add(board[i][j]);
			}
		}

		// col-traverse
		for (int i = 0; i < 9; i++) {
			colMap.put(i, new HashSet<>());
			for (int j = 0; j < 9; j++) {
				if (board[j][i] == '.') continue;
				if (colMap.get(i).contains(board[j][i])) return false;
				colMap.get(i).add(board[j][i]);
			}
		}

		for (int i = 0; i < 9; i++) {
			squMap.put(i, new HashSet<>());
		}

		// square-traverse
		for (int i = 0; i < 9; i++) {
			for (int j = 0 ; j < 9; j++) {
				if (board[i][j] == '.') continue;
				int boxNumber = (i / 3) * 3 + (j / 3);
				if (squMap.get(boxNumber).contains(board[i][j])) return false;
				squMap.get(boxNumber).add(board[i][j]);
			}
		}
		return true;
	}
}
