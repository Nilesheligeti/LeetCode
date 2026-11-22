class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>>ans=new ArrayList<>();
        
        powerset(nums,0,ans,new ArrayList<>());
        return ans;
    }

    void powerset(int[] nums,int idx,List<List<Integer>>ls,List<Integer>temp){

        if(idx==nums.length){
            ls.add(new ArrayList<>(temp));
            return;
        }

        temp.add(nums[idx]);
        powerset(nums,idx+1,ls,temp);
        temp.remove(temp.size()-1);
        powerset(nums,idx+1,ls,temp);
    }
}