class Solution {
    static List<List<Integer>>ans=new ArrayList<>();

    public List<List<Integer>> permute(int[] nums) {
        int n=nums.length;
        ans.clear();
        boolean[] visit=new boolean[n+1];
        per(nums,n,new ArrayList<>(),visit);

        return ans;

    }

    void per(int[] nums,int n,List<Integer>al,boolean[] v){
        if(al.size()==n){
            ans.add(new ArrayList<>(al));
            return;
        }

        for(int i=0;i<n;i++){
            if(!v[i]){
                v[i]=true;
                al.add(nums[i]);
                per(nums,n,al,v);
                al.remove(al.size()-1);
                v[i]=false;
            }
        }


    }
}