class Solution {

    public int orangesRotting(int[][] grid) {
        Queue<int []> q = new LinkedList<>();
        int freshOrangeCount = 0;
        int n = grid.length;
        int m = grid[0].length;
        for(int i =0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                }
                 if(grid[i][j]==1){
                    freshOrangeCount += 1;
                }
            }
        }
        if(freshOrangeCount ==0)return 0;
        int time =0;
        while(!q.isEmpty()){
            int s = q.size();
            for(int l=0;l<s;l++){
                int[] temp = q.poll();
                int i =temp[0];
                int j =temp[1];
                if(i+1<n && grid[i+1][j]==1){
                    grid[i+1][j]=2;
                    q.add(new int []{i+1,j});
                }
                if(j+1<grid[0].length && grid[i][j+1]==1){
                    grid[i][j+1]=2;
                    q.add(new int []{i,j+1});
                }
                if(i-1>=0 && grid[i-1][j]==1){
                    grid[i-1][j]=2;
                    q.add(new int []{i-1,j});
                }
                if(j-1 >= 0 && grid[i][j-1]==1){
                    grid[i][j-1]=2;
                    q.add(new int []{i,j-1});
                }
            }
            time++;
        }
        for(int i=0;i<n;i++){
            
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    return -1;
                }
            }
        }
        return time-1;

        
    }
}