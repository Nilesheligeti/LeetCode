class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>>ans=new ArrayList<>();
        
        for(int i=0;i<numRows;i++){

            List<Integer>row=new ArrayList<>();

            long res=1;
            row.add((int)res);

            for(int j=1;j<=i;j++){
                res=res*(i-j+1);
                res=res/j;
                row.add((int)res);
            }

            ans.add(row);
        }return ans;
    }
}