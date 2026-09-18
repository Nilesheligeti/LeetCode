class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low=1;
        int max=0;
        int n=piles.length;
        for(int i=0;i<n;i++){
            max=Math.max(max,piles[i]);
        }

        int high=max;

        long t_sum=0;

        long ans=0;

        while(low<=high){
            int mid=(low+high)/2;
            long reqtime=func(piles,mid);
            if(reqtime<=h){
                ans=mid;
                high=mid-1;
            }
            else low=mid+1;
        }

        return (int)ans;

    }


    long func(int[] piles,int m){
        long t_sum=0;
        for(int i=0;i<piles.length;i++){
            t_sum+=(piles[i]+m-1)/m;
        }
        return t_sum;
    }
}