class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>>ans=new ArrayList<>();
        function(candidates,target,0,ans,new ArrayList<>());
        return ans;
    }


    public void function(int[] candidates,int tar,int ind,List<List<Integer>>ans,List<Integer>list){
        if(ind==candidates.length){
            if(tar==0){
                ans.add(new ArrayList<>(list));
            }
            return;
        }


        if(candidates[ind]<=tar){
            list.add(candidates[ind]);
            function(candidates,tar-candidates[ind],ind,ans,list);
            list.remove(list.size()-1);
        }
        function(candidates,tar,ind+1,ans,list);
    }
}