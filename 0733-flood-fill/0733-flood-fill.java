class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m=image.length;
        int n=image[0].length;

        int currColor=image[sr][sc];
        if(currColor==color)return image;

        FixColor(image,sr,sc,m,n,currColor,color);

        return image;
    }

    void FixColor(int[][] image,int i,int j,int m,int n,int currColor,int color){
        if(i<0 || j<0 || i>=m || j>=n || image[i][j]!=currColor)return;

        image[i][j]=color;

        FixColor(image,i-1,j,m,n,currColor,color);
        FixColor(image,i+1,j,m,n,currColor,color);
        FixColor(image,i,j-1,m,n,currColor,color);
        FixColor(image,i,j+1,m,n,currColor,color);
    }
}