class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int ans=0;
        int m=grid.length;
        int n=grid[0].length;

        
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    ans=Math.max(ans,MaxArea(grid,i,j,m,n));
                }
            }
        }

        return ans;
    }

    int MaxArea(int[][] grid,int i,int j,int m,int n){
        if(i<0 || j<0 || i>=m || j>=n || grid[i][j]==0)return 0;

        grid[i][j]=0;
        int count=1;
        count+=MaxArea(grid,i+1,j,m,n);
        count+=MaxArea(grid,i-1,j,m,n);
        count+=MaxArea(grid,i,j+1,m,n);
        count+=MaxArea(grid,i,j-1,m,n);
        return count;
    }
}