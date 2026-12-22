class Solution {
    public int findJudge(int n, int[][] trust) {
        int indeg[]=new int[n+1];
        int outdeg[]=new int[n+1];

        for(int i=0;i<trust.length;i++){
            int v1=trust[i][0];
            int v2=trust[i][1];

            indeg[v2]++;
            outdeg[v1]++;
        }

        for(int i=1;i<n+1;i++){
            if(indeg[i]==n-1 && outdeg[i]==0){
                return i;
            }
        }
        return -1;
    }
}