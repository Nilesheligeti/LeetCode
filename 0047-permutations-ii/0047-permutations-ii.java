class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Set<List<Integer>>ans=new HashSet<>();
        //Arrays.sort(nums);
        permutate(nums,0,ans);
        return new ArrayList<>(ans);
    }

    public void permutate(int[] nums,int ind,Set<List<Integer>>ans){
        if(ind==nums.length){
            List<Integer>list=new ArrayList<>();
            for(int i=0;i<nums.length;i++){
                list.add(nums[i]);
            }
            ans.add(list);
        }

        for(int i=ind;i<nums.length;i++){
            swap(i,ind,nums);
            permutate(nums,ind+1,ans);
            swap(i,ind,nums);
        }
    }

    public void swap(int i,int j,int[] nums){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
}