class Solution {
    public int deleteGreatestValue(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;

        for(int arr[]:grid){
            Arrays.sort(arr);
        }

        int ans=0;
        for(int i=n-1;i>=0;i--){
            int max=0;
            for(int j=0;j<m;j++){
                max=Math.max(max,grid[j][i]);
            }
            ans+=max;
        }

        return ans;
    }
}