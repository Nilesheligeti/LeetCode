class Solution {
    static List<List<Integer>>ans=new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        int n=candidates.length;
        ans.clear();
        subsets(candidates,n,0,target,new ArrayList<>());
        return ans;
        
    }

    public void subsets(int[] nums,int n,int idx,int tar,List<Integer>ls){
        if(idx==n){
            if(tar==0){
                ans.add(new ArrayList<>(ls));
            }
            return;
        }

        if(nums[idx]<=tar){
            ls.add(nums[idx]);
            subsets(nums,n,idx,tar-nums[idx],ls);
            ls.remove(ls.size()-1);
        }

        subsets(nums,n,idx+1,tar,ls);
    }
}