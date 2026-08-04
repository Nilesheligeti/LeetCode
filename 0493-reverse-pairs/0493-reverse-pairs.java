class Solution {
    public int reversePairs(int[] nums) {
        int cnt=0;
        cnt=merge(nums,0,nums.length-1);
        return cnt;
    }


    public int merge(int[] nums,int low,int high){
        int cnt=0;
        if(low>=high)return cnt;
        int mid=(low+high)/2;
        cnt+=merge(nums,low,mid);
        cnt+=merge(nums,mid+1,high);
        cnt+=countpairs(nums,low,mid,high);
        mergesort(nums,low,mid,high);
        return cnt;
    }

    public void mergesort(int nums[],int low,int mid,int high){
        int i=low,j=mid+1,k=0;
        int ans[]=new int[high-low+1];

        while(i<=mid && j<=high){
            if(nums[i]<=nums[j]){
                ans[k++]=nums[i++];
            }
            else{
                ans[k++]=nums[j++];
            }
        }

        while(i<=mid){
            ans[k++]=nums[i++];
        }

        while(j<=high){
            ans[k++]=nums[j++];
        }

         k=0;
        for( i=low;i<=high;i++){
            nums[i]=ans[k++];
        }
    }

    public int countpairs(int nums[],int low,int mid,int high){
        int r=mid+1,c=0;
        for(int i=low;i<=mid;i++){
            while(r<=high && (long)nums[i]>2L*nums[r])r++;
            c+=(r-(mid+1));
        }
        return c;
    }
}