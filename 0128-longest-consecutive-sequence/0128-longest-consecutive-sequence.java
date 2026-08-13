class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;

        Set<Integer>set=new HashSet<>();
        for(int x:nums)set.add(x);
        int res=0;
        int cnt=0;

        for(int x:set){
            if(!set.contains(x-1)){
                cnt=1;
                while(set.contains(x+1)){
                    cnt++;
                    x++;
                }
               res=Math.max(res,cnt); 
            }
        }   
        return res;
    }
}