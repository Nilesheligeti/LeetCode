class Solution {
    public double myPow(double x, int n) {
        double ans=1;
        boolean sign=false;

        if(n<0)sign=true;
        n=Math.abs(n);
        for(int i=0;i<32;i++){
            if((n &(1<<i))!=0)ans=ans*x;
            x=x*x;
        }
        return sign?(double)(1/ans):(double)ans;

    }
}