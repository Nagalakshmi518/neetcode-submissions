class Solution {
    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int fresh=0;
        int minutes=0;
        Queue<int[]>q=new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                   q.add(new int[]{i,j});
                }
                if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        int[][]directions={{-1,0},{1,0},{0,1},{0,-1}};
        while(!q.isEmpty() && fresh>0){
            int size =q.size();
            for(int k=0;k<size;k++){
                int[]curr=q.poll();
                int row=curr[0];
                int col=curr[1];
            for(int[]dir:directions){
                int newRow=row+dir[0];
                int newCol=col+dir[1];
                if(newRow>=0&&newRow<n&&newCol>=0&&newCol<m&&grid[newRow][newCol]==1){
grid[newRow][newCol]=2;
fresh--;
q.add(new int[]{newRow,newCol});
                }
            }
            }
            minutes++;
        }
        if(fresh>0){
            return -1;
        }
        return minutes;
    }
}
