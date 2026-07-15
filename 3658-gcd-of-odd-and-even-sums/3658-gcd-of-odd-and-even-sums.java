class Solution {
    public int gcdOfOddEvenSums(int n) {
        
        int oddsum=n*n;
        int evensum=n*(n+1);

        int ans=gcd(oddsum,evensum);
        //System.out.println(ans);
        return ans;
    }

    public static int gcd(int a,int b){
        if(b==0)return a;
        return gcd(b,a%b);
    }
}