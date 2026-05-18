class Solution {
    public int majorityElement(int[] nums) {
        int ele=-1,c=0;
        for(int i=0;i<nums.length;i++){
            if(c==0){
                ele=nums[i];
                c=1;
            }
            else if(nums[i]==ele){
                c++;
            }
            else c--;
        }
        return ele;
    }
}