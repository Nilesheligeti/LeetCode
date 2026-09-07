class Solution {
    static Set<List<Integer>>ans=new HashSet<>();

    public List<List<Integer>> permuteUnique(int[] nums) {
        ans.clear();
        Arrays.sort(nums);
        permute(0,nums,nums.length);
        return new ArrayList<>(ans);
    }

    void permute(int ind,int[] nums,int n){
        if(ind==n){
            List<Integer>ls=new ArrayList<>();
            for(int i=0;i<n;i++){
                ls.add(nums[i]);
            }
            ans.add(ls);
            return;
        }

        for(int i=ind;i<n;i++){
            swap(i,ind,nums);
            permute(ind+1,nums,n);
            swap(i,ind,nums);
        }
    }

    void swap(int i,int j,int[] nums){
        
            int temp=nums[i];
            nums[i]=nums[j];
            nums[j]=temp;
          
    }
}