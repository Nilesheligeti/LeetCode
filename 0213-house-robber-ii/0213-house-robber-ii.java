class Solution {
    public int rob(int[] nums) {
        int one=houserob(nums,0,nums.length-2);
        int two=houserob(nums,1,nums.length-1);
        return Math.max(one,two);
    }

    int houserob(int[] nums,int st,int end){
        int previous2=0;
        if(nums.length==1)return nums[0];
        int previous1=nums[st];

        for(int i=st+1;i<=end;i++){
            int skip=previous1;
            int take=nums[i]+previous2;
            previous2=previous1;
            previous1=Math.max(skip,take);
        }
        return previous1;

    }
}