class Solution {
    public int thirdMax(int[] nums) {
        long large=Long.MIN_VALUE;
        long sec_large=Long.MIN_VALUE;
        long third_large=Long.MIN_VALUE;

        for(int i=0;i<nums.length;i++){

           // if(nums[i]==large || nums[i]==sec_large || nums[i]==third_large)continue;

            if( nums[i]>large){
                third_large=sec_large;
                sec_large=large;
                large=nums[i];
            }
            else if(nums[i]>sec_large && nums[i]!=large){
                third_large=sec_large;
                sec_large=nums[i];
            }
            else if(nums[i]>third_large && nums[i]!=sec_large && nums[i]!=large ){
                third_large=nums[i];
            }
        }
        if(third_large==Long.MIN_VALUE)third_large=large;
        return (int)third_large;
    }
}