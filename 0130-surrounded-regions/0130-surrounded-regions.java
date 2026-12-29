class Solution {

    private static final int[][] DIRECTIONS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    private static final char O = 'O';
    private static final char X = 'X';

    public void solve(char[][] board) {
        var m = board.length;
        var n = board[0].length;

        var seen = new boolean[m][n];
        var lastRow = m - 1;
        var lastCol = n - 1;

        for (var row = 0; row < m; row++) {
            dfs(board, row, 0, seen);
            dfs(board, row, lastCol, seen);
        }

        for (var col = 1; col < lastCol; col++) {
            dfs(board, 0, col, seen);
            dfs(board, lastRow, col, seen);
        }

        for (var row = 1; row < lastRow; row++) {
            for (var col = 1; col < lastCol; col++) {
                if (board[row][col] == O && !seen[row][col]) {
                    board[row][col] = X;
                }
            }
        }
    }

    private void dfs(char[][] board, int row, int col, boolean[][] seen) {
        if (row < 0 || row == board.length) return;
        if (col < 0 || col == board[0].length) return;
        if (seen[row][col]) return;
        if (board[row][col] == X) return;

        seen[row][col] = true;

        for (var direction : DIRECTIONS) {
            dfs(board, row + direction[0], col + direction[1], seen);
        }
    }
}