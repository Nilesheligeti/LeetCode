class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        int arr[]={1,2,3,4,5,6,7,8,9};
        List<List<Integer>> ans=new ArrayList<>();
        fun(arr,k,n,0,ans,new ArrayList<>());
        return ans;
    }


    public void fun(int[] arr,int k,int n,int ind,List<List<Integer>>ans,List<Integer>list){
        if(k==0){
            if(n==0){
                ans.add(new ArrayList(list));
            }
            return;
        }

        for(int i=ind;i<arr.length;i++){
            list.add(arr[i]);
            fun(arr,k-1,n-arr[i],i+1,ans,list);
            list.remove(list.size()-1);
        }
    }
}