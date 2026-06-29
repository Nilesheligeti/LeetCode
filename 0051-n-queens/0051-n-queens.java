class Solution {

    List<List<String>>ans=new ArrayList<>();

    public List<List<String>> solveNQueens(int n) {
       List<List<String>>mat=new ArrayList<>();
       for(int i=0;i<n;i++){
        List<String>temp=new ArrayList<>();
            for(int j=0;j<n;j++){
                temp.add(".");
            }
            mat.add(temp);
       }

       Nqueens(mat,0,n);
       return ans;
    }

    public void Nqueens(List<List<String>>mat,int ind,int n){
        if(ind==n){
             List<String>temp=new ArrayList<>();
            for(int i=0;i<n;i++){
               StringBuilder sb=new StringBuilder();
                for(int j=0;j<n;j++){
                    sb.append(mat.get(i).get(j));
                }
                temp.add(sb.toString());
            }
            ans.add(temp);
            return;
        }

        for(int j=0;j<n;j++){
            if(isSafe(mat,ind,j,n)){
                mat.get(ind).set(j,"Q");
                Nqueens(mat,ind+1,n);
                mat.get(ind).set(j,".");
            }
        }
    }


    public boolean isSafe(List<List<String>>mat, int row,int col,int n){
        
        for(int i=row-1;i>=0;i--){
            if(mat.get(i).get(col).equals("Q"))return false;
        }

        for(int i=row-1, j=col-1; i>=0&& j>=0;i--, j--){
            if(mat.get(i).get(j).equals("Q"))return false;
        }

        for(int i=row-1, j=col+1;i>=0 && j<n;i--,j++){
            if(mat.get(i).get(j).equals("Q"))return false;
        }

        return true;
    }

    
}