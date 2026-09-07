class Solution {
    static List<List<Integer>>ans=new ArrayList<>();

    public List<List<Integer>> combine(int n, int k) {
        ans.clear();
        combinations(n,k,1,new ArrayList<>());
        return ans;
    }

    public void combinations(int n,int k,int i,List<Integer>ls){
        
        if(ls.size()==k){
            ans.add(new ArrayList<>(ls));
            return;
        }
            
        if(i>n)return;

        ls.add(i);
        combinations(n,k,i+1,ls);
        ls.remove(ls.size()-1);
        combinations(n,k,i+1,ls);
    }
}