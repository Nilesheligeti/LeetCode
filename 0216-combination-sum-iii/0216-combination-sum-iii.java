class Solution {
    static List<List<Integer>>ans=new ArrayList<>();

    public List<List<Integer>> combinationSum3(int k, int n) {
        ans.clear();
        combination(1,k,n,new ArrayList<>());
        return ans;
    }

    public void combination(int ind,int k,int n,List<Integer>ls){
        if(ls.size()==k){
            if(n==0)
            ans.add(new ArrayList<>(ls));
            return;
        }

        for(int i=ind;i<=9;i++){
            if(i>n)break;
            ls.add(i);
            combination(i+1,k,n-i,ls);
            ls.remove(ls.size()-1);

        }
    }
}