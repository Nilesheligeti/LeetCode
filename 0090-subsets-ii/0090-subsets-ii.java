class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>>ans=new ArrayList<>();

        subsets(nums,0,ans,new ArrayList<>());
        return ans;
   }

   public void subsets(int[] nums,int ind,List<List<Integer>>ans,List<Integer>list){
    ans.add(new ArrayList<>(list));
    for(int i=ind;i<nums.length;i++){
        if(i>ind && nums[i]==nums[i-1])continue;
        list.add(nums[i]);
        subsets(nums,i+1,ans,list);
        list.remove(list.size()-1);
    }
   }
}