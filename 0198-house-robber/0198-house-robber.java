class Solution {
    public int rob(int[] nums) {
        int dp[]=new int[nums.length+1];

        for(int i=0;i<=nums.length;i++){
            dp[i]=-1;
        }

        return houserob(0,nums.length,dp,nums);
    }

    int houserob(int ind,int n,int[] dp,int[] nums){
        if(ind>=n)return 0;
        if(dp[ind]!=-1)return dp[ind];
        int skip=houserob(ind+1,n,dp,nums);
        int take=nums[ind]+houserob(ind+2,n,dp,nums);
        dp[ind]=Math.max(skip,take);
        return dp[ind];

    }
}