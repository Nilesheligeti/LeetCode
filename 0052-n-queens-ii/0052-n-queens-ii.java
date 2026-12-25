class Solution {
    public int totalNQueens(int n) {
        
        List<List<String>>ans=new ArrayList<>();

        char mat[][]=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                mat[i][j]='.';
            }
        }

        NQueens(mat,0,n,ans);
        return ans.size();
    }

    public void NQueens(char[][] mat,int ind,int n,List<List<String>>ans){

        if(ind==n){
            List<String>res=new ArrayList<>();
            for(int i=0;i<n;i++){
                res.add(new String(mat[i]));
            }
            ans.add(res);
        }
        
        for(int j=0;j<n;j++){
            if(isSafe(mat,ind,j,n)){
                mat[ind][j]='Q';
                NQueens(mat,ind+1,n,ans);
                mat[ind][j]='.';
            }
        }
    }

    public boolean isSafe(char mat[][],int row,int col,int n){
        for(int i=row-1;i>=0;i--){
            if(mat[i][col]=='Q')return false;
        }

        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
            if(mat[i][j]=='Q')return false;
        }

        for(int i=row-1,j=col+1;i>=0 && j<n;i--,j++){
            if(mat[i][j]=='Q')return false;
        }

        return true;
    }
}
