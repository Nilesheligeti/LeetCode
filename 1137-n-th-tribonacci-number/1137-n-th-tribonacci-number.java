class Solution {
    public int tribonacci(int n) {
        int dp[]=new int[n+1];
        for(int i=0;i<n+1;i++)dp[i]=-1;
        return nth_tribonnaci(n,dp);
    }

    int nth_tribonnaci(int n,int[] dp){
        if(n==0)return 0;
        if(n==1 || n==2)return 1;
        if(dp[n]!=-1)return dp[n];
        int a=nth_tribonnaci(n-1,dp);
        int b=nth_tribonnaci(n-2,dp);
        int c=nth_tribonnaci(n-3,dp);
        dp[n]=a+b+c;
        return dp[n];
    }
}