class Solution {
    public boolean exist(char[][] board, String word) {

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {

                int startIdx = 0;
                if (startIdx < word.length() && word.charAt(startIdx) == board[row][col]) {

                    // Return immediately as soon as any valid starting cell finds the full word.
                    if (dfs(board, word, startIdx, row, col, new HashSet<>())) return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int startIdx, 
                        int row, int col, Set<List<Integer>> set) {

        // Base case: Matched every character of 'word'.
        if (startIdx == word.length()) {
            return true;
        }

        // Out-of-bounds check: Only reject indices strictly outside [0, length - 1]
        if (row < 0 || row > board.length-1 || col < 0 || col > board[0].length-1) {

            return false;
        }

        List<Integer> cell = List.of(row, col);
        // Prevent revisiting a cell already used in the current word path.
        if (set.contains(cell)) {
            return false;
        }

        // Character mismatch at current position along the word.
        if (word.charAt(startIdx) != board[row][col]) {

            return false;
        }

        // Choose: Mark current cell as visited in this path.
        set.add(cell);

        // Explore all 4 neighbors for the next character (startIdx + 1).
        // Short-circuit with || so if any direction succeeds, we propagate true up.
        boolean found = dfs(board, word, startIdx + 1, row, col - 1, set) || // Left
                        dfs(board, word, startIdx + 1, row, col + 1, set) || // Right
                        dfs(board, word, startIdx + 1, row - 1, col, set) || // Up
                        dfs(board, word, startIdx + 1, row + 1, col, set);   // Down

        // Un-choose (Backtrack): Remove the coordinate object from the Set so other
        // branches can reuse this cell.
        set.remove(cell);

    return found;    
    }
}
