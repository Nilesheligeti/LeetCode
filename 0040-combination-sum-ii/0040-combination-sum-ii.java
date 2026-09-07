class Solution {
    static Set<List<Integer>>ans=new HashSet<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        int n=candidates.length;
        ans.clear();
        combination(candidates,n,0,target,new ArrayList<>());
        return new ArrayList<>(ans);
    }

    public static void combination(int[] nums,int n,int idx,int tar,List<Integer>ls){
        
            if(tar==0){
                ans.add(new ArrayList<>(ls));
            }
            
        

        for(int i=idx;i<n;i++){
            if(i>idx && nums[i]==nums[i-1])continue;
            if(nums[i]>tar)break;
            ls.add(nums[i]);
            combination(nums,n,i+1,tar-nums[i],ls);
            ls.remove(ls.size()-1);
        }

        
    }
}