class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer>hm=new HashMap<>();
        int n=nums.length;

        for(int i=0;i<n;i++){
            int need=target-nums[i];
            if(hm.containsKey(need)){
                int ind=hm.get(need);
                return new int[]{ind,i};
            }
            hm.put(nums[i],i);
        }
        return new int[]{-1,-1};
    }
}