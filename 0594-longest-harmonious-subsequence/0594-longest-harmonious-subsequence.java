class Solution {
    public int findLHS(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int l=0;
        int ans=0;

        for(int r=0;r<n;r++){
            while(nums[r]-nums[l]>1)l++;
            if(nums[r]-nums[l]==1){
                ans=Math.max(r-l+1,ans);
            }
        }
        return ans;
    }
}