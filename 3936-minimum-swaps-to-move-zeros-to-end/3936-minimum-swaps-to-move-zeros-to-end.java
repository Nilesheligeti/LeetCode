class Solution {
    public int minimumSwaps(int[] nums) {
        int n=nums.length;
        int zero=0;
        for(int i:nums){
            if(i==0)zero++;
        }

        int correct=0;
        for(int i=n-zero;i<n;i++){
            if(nums[i]==0)correct++;
        }
        return Math.abs(zero-correct);
    }
}