class Solution {
    public boolean exist(char[][] board, String word) {
        int row=board.length;
        int col=board[0].length;

        if(row==1 && col==1){
            String x=""+board[0][0];
            return word.equals(x);
        }

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(WordSearch(board,i,j,row,col,word,"")){
                    return true;
                }
            }
        }

        return false;
        
    }

    public boolean WordSearch(char[][] board,int i,int j,int row,int col,String word,String temp){
         if(temp.equals(word)){
            return true;
        }
        
        if(i<0 || i>=row || j<0 || j>=col || board[i][j]=='0')return false;

        if(board[i][j]!=word.charAt(temp.length()))return false;

        char ch=board[i][j];
        board[i][j]='0';
        boolean ans= WordSearch(board,i+1,j,row,col,word,temp+ch) ||
        WordSearch(board,i,j+1,row,col,word,temp+ch) || 
        WordSearch(board,i,j-1,row,col,word,temp+ch) ||
        WordSearch(board,i-1,j,row,col,word,temp+ch);
        board[i][j]=ch;

        
        return ans;
    }
}