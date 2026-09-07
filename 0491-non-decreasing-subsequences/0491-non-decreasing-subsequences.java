class Solution {
    static Set<List<Integer>>ans=new HashSet<>();

    public List<List<Integer>> findSubsequences(int[] nums) {
        
        int n=nums.length;
        ans.clear();
        seq(nums,n,0,new ArrayList<>());
        return new ArrayList<>(ans);

    }

    public void seq(int[] nums,int n,int idx,List<Integer>ls){
        
            if(ls.size()>1)
            ans.add(new ArrayList<>(ls));
            
        

        for(int i=idx;i<n;i++){
            if(ls.size()==0 || nums[i]>=ls.get(ls.size()-1)){
                ls.add(nums[i]);
                seq(nums,n,i+1,ls);
                ls.remove(ls.size()-1);
            }
        }
    }
}