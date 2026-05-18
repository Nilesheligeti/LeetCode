class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1)
            return Integer.MAX_VALUE;

        if(dividend==divisor)return 1;

        boolean sign=true;

        if(dividend>0 && divisor<0)sign=false;
        if(dividend<0 && divisor>0)sign=false;
    
        long n=Math.abs((long)dividend);
        long d=Math.abs((long)divisor);

        long ans=0;
        while(n>=d){
            long ct=0;
            while(n>=(d<<(ct+1))){
                ct++;
            }

            ans+=(1L<<ct);
            n=n-((d<<ct));
        }

        if(ans>Integer.MAX_VALUE && sign==true)return Integer.MAX_VALUE;
        if(ans<=Integer.MIN_VALUE && sign==false)return Integer.MIN_VALUE;
        return (sign)?(int)ans :(int)ans*-1;
        

    }
}