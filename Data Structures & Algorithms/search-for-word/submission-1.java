class Solution {
    public boolean exist(char[][] board, String word) {
        final boolean[][] visited = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; ++i) {
            for (int j = 0; j < board[0].length; ++j) {
                if (board[i][j] == word.charAt(0) && 
                    search(board, visited, i, j, 0, word)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean search(char[][] board, boolean[][] visited, int row, int col, int idx, String word) {
        if (idx == word.length() - 1) {
            return true;
        }
        visited[row][col] = true;
        char nextChar = word.charAt(idx + 1);

        boolean leftCharMatch = 
            (col - 1 >= 0 && col - 1 < board[0].length) &&
            !visited[row][col - 1] &&
            board[row][col - 1] == nextChar &&
            search(board, visited, row, col - 1, idx + 1, word);

        boolean rightCharMatch = 
            (col + 1 >= 0 && col + 1 < board[0].length) &&
            !visited[row][col + 1] &&
            board[row][col + 1] == nextChar &&
            search(board, visited, row, col + 1, idx + 1, word);

        boolean belowCharMatch = 
            (row + 1 >= 0 && row + 1 < board.length) &&
            !visited[row + 1][col] &&
            board[row + 1][col] == nextChar &&
            search(board, visited, row + 1, col, idx + 1, word);

        boolean aheadCharMatch = 
            (row - 1 >= 0 && row - 1 < board.length) &&
            !visited[row - 1][col] &&
            board[row - 1][col] == nextChar &&
            search(board, visited, row - 1, col, idx + 1, word);
    
        visited[row][col] = false;

        return leftCharMatch || rightCharMatch || belowCharMatch || aheadCharMatch;
    }

}
