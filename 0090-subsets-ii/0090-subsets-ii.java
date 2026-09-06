class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>>ans=new ArrayList<>();
        List<Integer>ls=new ArrayList<>();

        subsets(nums,nums.length,0,ans,ls);
        return ans;
    }

    public void subsets(int[]nums,int n,int ind,List<List<Integer>>ans,List<Integer>ls){
        ans.add(new ArrayList<>(ls));
        for(int i=ind;i<n;i++){
            if(i!=ind && nums[i]==nums[i-1])continue;
            ls.add(nums[i]);
            subsets(nums,n,i+1,ans,ls);
            ls.remove(ls.size()-1);
        }
    }
}