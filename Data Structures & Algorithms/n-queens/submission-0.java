class Solution {
    private boolean[][] board;
    private boolean columns[];
    private int n;

    public List<List<String>> solveNQueens(int n) {
        final List<List<String>> res = new ArrayList<>();
        
        this.n = n;
        board = new boolean[n][n];
        columns = new boolean[n];
        
        dfs(res, 0);
        return res;
    }

    private void dfs(
            List<List<String>> res,
            int row) {
        if (row == n) {
            res.add(
                Arrays.stream(board).map(
                    // boolean[]

                    arr -> {
                        StringBuilder sb = new StringBuilder();
                        for (boolean b: arr) {
                            sb.append(b ? "Q" : ".");
                        }
                        return sb.toString();
                    }
                ).toList()
            );
        }

        for (int col = 0; col < n; ++col) {
            if (cellFree(row, col)) {
                board[row][col] = true;
                columns[col] = true;
                dfs(res, row + 1);
                board[row][col] = false;
                columns[col] = false;
            }
        }
    }

    private boolean cellFree(int row, int col) {
        if (columns[col]) {
            return false;
        }

        int currRow = row;
        int currCol = col;
        while (currRow < n - 1 && currCol < n - 1) {
            currRow++;
            currCol++;
            if (board[currRow][currCol]) {
                return false;
            }
        }
        currRow = row;
        currCol = col;
        while (currRow > 0 && currCol < n - 1) {
            currRow--;
            currCol++;
            if (board[currRow][currCol]) {
                return false;
            }
        }
        currRow = row;
        currCol = col;
        while (currRow > 0 && currCol > 0) {
            currRow--;
            currCol--;
            if (board[currRow][currCol]) {
                return false;
            }
        }
        currRow = row;
        currCol = col;
        while (currRow < n - 1 && currCol > 0) {
            currRow++;
            currCol--;
            if (board[currRow][currCol]) {
                return false;
            }
        }

        return true;
    }
}
