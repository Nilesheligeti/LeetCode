class Solution {
    public int[] searchRange(int[] nums, int target) {
        int f=-1,l=-1;
        int low=0,high=nums.length-1,mid=-1;
        while(low<=high){
            mid=low+(high-low)/2;
            if(nums[mid]>=target){
                
                high=mid-1;
            }
            else
                low=mid+1;
        }

        if(low==nums.length || nums[low]!=target)
        return new int[]{-1,-1};
        f=low;
        low=0;
        high=nums.length-1;
        mid=-1;
        while(low<=high){
            mid=low+(high-low)/2;
            if(nums[mid]>target){
                ;
                high=mid-1;
            }
            else
                low=mid+1;
                
        }
        l=high;
        return new int []{f,l};

    }
}