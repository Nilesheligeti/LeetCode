class Solution {
    public int splitArray(int[] nums, int k) {
        int sum=0;
        int max=-1;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            max=Math.max(max,nums[i]);
        }

        int l=max;
        int h=sum;
        int ans=0;

        while(l<=h){
            int m=(l+h)/2;
            if(isValid(nums,k,m,nums.length)){
                ans=m;
                h=m-1;
            }
            else l=m+1;
        }

        return ans;
    }

    boolean isValid(int nums[],int k,int m,int n){
        int sum=0;
        int w=1;
        for(int i=0;i<n;i++){
            if(sum+nums[i]>m){
                w++;
                sum=nums[i];
            }
            else sum+=nums[i];

            if(w>k)return false;
        }

        return true;
    }

}