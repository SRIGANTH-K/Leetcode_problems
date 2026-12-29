class Solution {
    public void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;
        for(int i=0;i<n;i++){
            dfs(board,i,0);
            dfs(board,i,m-1);
        }
        for(int j=0;j<m;j++){
            dfs(board,0,j);
            dfs(board,n-1,j);
        }
        for(int k=0;k<n;k++){
            for(int l=0;l<m;l++){
                if(board[k][l] == 'O'){
                    board[k][l] = 'X';
                }else if(board[k][l] == 'S'){
                    board[k][l] = 'O';
                }
            }
        }
    }
    public void dfs(char[][] board, int i, int j){
        int n = board.length;
        int m = board[0].length;
        if(i<0 || j<0 || i>=n || j>=m || board[i][j] != 'O'){
            return;
        }else{
            board[i][j] = 'S';
            dfs(board, i,j+1);
            dfs(board, i+1,j);
            dfs(board, i-1,j);
            dfs(board, i,j-1);
        }
    }
}