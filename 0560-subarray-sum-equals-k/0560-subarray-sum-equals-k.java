class Solution {
    public int subarraySum(int[] nums, int k) {

        int n=nums.length;
        int sum=0;
        Map<Integer,Integer>mp=new HashMap<>();
        int cnt=0;
        mp.put(0,1);

        for(int i=0;i<n;i++){
            sum+=nums[i];
            int need=sum-k;
            cnt+=mp.getOrDefault(need,0);
            mp.put(sum,mp.getOrDefault(sum,0)+1);

        }

        return cnt;
        
    }
}