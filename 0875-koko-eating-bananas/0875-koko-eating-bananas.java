class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;

        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            max=Math.max(max,piles[i]);
        }
        int low=1,high=max;
        long reqtime=0;


        while(low<=high){
            int mid=(low+high)/2;
             reqtime=fun(piles,mid);
            if(reqtime<=h){
                high=mid-1;
            }
            else low=mid+1;
        }
        return low;
    }

    public long fun(int[] piles,int mid){
        long t_h=0;
        for(int i=0;i<piles.length;i++){
            t_h+=(piles[i]+mid-1)/mid;
        }
        return t_h;
    }
}