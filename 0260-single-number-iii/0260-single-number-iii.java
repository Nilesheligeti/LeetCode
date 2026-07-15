class Solution {
    public int[] singleNumber(int[] nums) {
        int xor=0;
        int n=nums.length;
        
        for(int i=0;i<n;i++){
            xor=xor^nums[i];
        }

        int val=0;
        for(int i=0;i<32;i++){
            if((xor & (1<<i))!=0)val=i;
        }

        int b1=0,b2=0;

        for(int i=0;i<n;i++){
            if((nums[i]&(1<<val))!=0)b1=b1^nums[i];
            else b2=b2^nums[i];
        }


        
        return new int[]{b1,b2};
    }
}