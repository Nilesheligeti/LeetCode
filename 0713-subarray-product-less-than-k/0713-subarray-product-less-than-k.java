class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k<=1)return 0;

        int l=0;
        int r=0;
        int pro=1;
        int c=0;

        for(r=0;r<nums.length;r++){
            pro=pro*nums[r];
            while(pro>=k){
                pro=pro/nums[l];
                l++;
            }
            c+=(r-l+1);
        }

        return c;
    }
}