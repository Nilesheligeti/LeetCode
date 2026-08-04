class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer>ans=new ArrayList<>();
        int n=nums.length;
       

        int max=nums[0];
        int min=nums[0];


        for(int i=0;i<n;i++){
            
            max=Math.max(max,nums[i]);
            min=Math.min(min,nums[i]);
            
        }

         boolean cnt[]=new boolean[max+1];

         for(int i=0;i<n;i++){
            cnt[nums[i]]=true;
         }

        for(int i=min;i<=max;i++){
            if(!cnt[i])ans.add(i);
        }
      //  return ans;
        

        

        return ans;
    }
}