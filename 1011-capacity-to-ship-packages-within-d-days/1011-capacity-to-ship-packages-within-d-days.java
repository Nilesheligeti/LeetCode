class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low=0;
        int high=0;

        for(int i=0;i<weights.length;i++){
            low=Math.max(low,weights[i]);
            high+=weights[i];
        }

        int ans=0;

        while(low<=high){
            int mid=(low+high)/2;
            int reqdays=func(weights,mid);
            if(reqdays<=days){
                ans=mid;
                high=mid-1;
                
            }
            else low=mid+1;
        }
        return ans;
    }


    int func(int[] weights,int mid){
        int sum=0;
        int day=1;
        for(int i=0;i<weights.length;i++){
            if(sum+weights[i]>mid){
                day++;
                sum=weights[i];
            }
            else{
                sum+=weights[i];
            }
        }
        return day;
    }
}