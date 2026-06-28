class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>>ans=new ArrayList<>();
        Arrays.sort(candidates);
        fun(candidates,target,ans,new ArrayList<>(),0);
        return ans;
    }


    public void fun(int[] nums,int tar,List<List<Integer>>ans,List<Integer>list,int ind){
        if(tar==0){
            ans.add(new ArrayList<>(list));
            return;
        }

        for(int i=ind;i<nums.length;i++){
            if(i>ind && nums[i]==nums[i-1])continue;
            if(nums[i]>tar)break;
            list.add(nums[i]);
            fun(nums,tar-nums[i],ans,list,i+1);
            list.remove(list.size()-1);

        }
    }
}