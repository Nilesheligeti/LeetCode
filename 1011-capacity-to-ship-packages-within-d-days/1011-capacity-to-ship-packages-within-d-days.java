class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<weights.length;i++){
            max=Math.max(max,weights[i]);
            sum+=weights[i];
        }

        int low=max;
        int high=sum;
        while(low<=high){
            int mid=(low+high)/2;
            int day=fun(weights,mid);
            if(day<=days)high=mid-1;
            else low=mid+1;
        }
        return low;
    }


    int fun(int[] weights,int mid){
        int day=1;
        long sum=0;
        for(int i=0;i<weights.length;i++){
            if(sum+weights[i]>mid){
                day++;
                sum=weights[i];
            }
            else sum+=weights[i];
        }
        return day;
    }
}