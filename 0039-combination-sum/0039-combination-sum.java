class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>>ans=new ArrayList<>();
        Candidatesum(candidates,target,0,ans,new ArrayList<>());
        return ans;
    }

    public void Candidatesum(int[] nums,int tar,int idx,List<List<Integer>>ans,List<Integer>temp){
        if(idx==nums.length){
            if(tar==0){
                ans.add(new ArrayList<>(temp));
            }return;
        }

        if(nums[idx]<=tar){
            temp.add(nums[idx]);
            Candidatesum(nums,tar-nums[idx],idx,ans,temp);
            temp.remove(temp.size()-1);
        }

        Candidatesum(nums,tar,idx+1,ans,temp);
    }
}