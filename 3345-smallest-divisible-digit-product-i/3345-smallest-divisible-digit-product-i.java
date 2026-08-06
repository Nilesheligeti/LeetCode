class Solution {
    public int smallestNumber(int n, int t) {
        
        
        for(int i=n;;i++){
            int pro=1;
            int j=i;
            while(j>0){
                int r=j%10;
                pro=pro*r;
                j=j/10;
            }
            if(pro%t==0)return i;
        }
      
    }
}