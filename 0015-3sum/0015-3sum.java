class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>>ans=new HashSet<>();
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            Set<Integer>seen=new HashSet<>();
            for(int j=i+1;j<n;j++){
                int third=-(nums[i]+nums[j]);
                if(seen.contains(third)){
                    List<Integer>list=Arrays.asList(nums[i],nums[j],third);
                    Collections.sort(list);
                    ans.add(list);
                }
                seen.add(nums[j]);
            }

        }
        return new ArrayList<>(ans);

    }
}