class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        
        int n = A.length;
        
        int[] ans = new int[n];
        
        boolean[] visitedA = new boolean[n + 1];
        boolean[] visitedB = new boolean[n + 1];
        
        int count = 0;
        
        for(int i = 0; i < n; i++) {
            
            visitedA[A[i]] = true;
            visitedB[B[i]] = true;
            
            if(visitedB[A[i]]) {
                count++;
            }
            
            if(A[i] != B[i] && visitedA[B[i]]) {
                count++;
            }
            
            ans[i] = count;
        }
        
        return ans;
    }
}