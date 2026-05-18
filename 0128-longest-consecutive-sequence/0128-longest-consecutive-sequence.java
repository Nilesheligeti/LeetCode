class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer>set=new HashSet<>();

        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int max=0;
        for(int it:set){
            if(!set.contains(it-1)){
                int c=1;
                int x=it;
                while(set.contains(x+1)){
                    x++;
                    c++;
                }
                max=Math.max(max,c);
            }
        }
        return max;
    }
}