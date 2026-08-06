class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {

        List<Integer>ans=new ArrayList<>();

        int n=nums.length;
        boolean cnt[]=new boolean[n+1];
        for(int i=0;i<n;i++){
            cnt[nums[i]]=true;
        }

        for(int i=1;i<=n;i++){
            if(!cnt[i])ans.add(i);
        }
return ans;
        
    }
}