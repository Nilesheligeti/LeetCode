class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>>ans=new ArrayList<>();

        int n=(1<<(nums.length));
        for(int i=0;i<n;i++){
            List<Integer>list=new ArrayList<>();

            for(int j=0;j<nums.length;j++){
                if(((1<<j)&i)!=0)list.add(nums[j]);
            }
            ans.add(list);
        }
        return new ArrayList<>(ans);
    }
}