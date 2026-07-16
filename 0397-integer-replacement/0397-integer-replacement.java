class Solution {
    public int integerReplacement(int n) {
        long m=(long)n;
        int cnt=0;
        while(m>1){
            if((m&1)==0){
                m=m>>1;
            }
            else{
                if(m==3||(m&3)==1)m--;
                else m++;
            }
            cnt++;
        }

        return cnt;
    }
}