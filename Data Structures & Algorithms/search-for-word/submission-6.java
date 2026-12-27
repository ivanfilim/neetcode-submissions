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

        if (searchFurther(board, visited, row, col - 1, idx + 1, word)) {
            //visited[row][col] = false;
            return true;    
        } else if (searchFurther(board, visited, row, col + 1, idx + 1, word)) {
            //visited[row][col] = false;
            return true; 
        } else if (searchFurther(board, visited, row + 1, col, idx + 1, word)) {
            //visited[row][col] = false;
            return true; 
        } else if (searchFurther(board, visited, row - 1, col, idx + 1, word)) {
            visited[row][col] = false;
            return true; 
        }

        visited[row][col] = false;

        return false;
    }

    private boolean searchFurther(char[][] board, boolean[][] visited, int row, int col, int idx, String word) {
        return (row >= 0 && row < board.length) && 
                (col >= 0 && col < board[0].length) &&
                !visited[row][col] &&
                board[row][col] == word.charAt(idx) &&
                search(board, visited, row, col, idx, word);
    }

}
