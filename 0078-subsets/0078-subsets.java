class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>>ans=new ArrayList<>();
        List<Integer>al=new ArrayList<>();
/*
        int n=(1<<(nums.length));
        for(int i=0;i<n;i++){
            List<Integer>list=new ArrayList<>();

            for(int j=0;j<nums.length;j++){
                if(((1<<j)&i)!=0)list.add(nums[j]);
            }
            ans.add(list);
        }
        return new ArrayList<>(ans);*/


        powerset(nums,ans,0,al);
        return ans;
        
    }

    public void powerset(int[] nums,List<List<Integer>>ans,int idx,List<Integer>al) {
        if(idx==nums.length){
            ans.add(new ArrayList<>(al));
            return;
        }
        powerset(nums,ans,idx+1,al);
        al.add(nums[idx]);

        powerset(nums,ans,idx+1,al);
        al.remove(al.size()-1);
        
    }
}