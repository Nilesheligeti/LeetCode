class Solution {
    public int findKthLargest(int[] nums, int k) {
        int target=nums.length-k;
        return quickselect(nums,0,nums.length-1,target);
    }

    public int quickselect(int[] nums,int left,int right,int target){
        int pivot=nums[right];
        int p=left;

        for(int i=left;i<right;i++){
            if(nums[i]<pivot){
                swap(nums,p,i);
                p++;
            }
        }

        swap(nums,p,right);

        if(p<target){
            return quickselect(nums,p+1,right,target);
        }
        else if(p>target){
            return quickselect(nums,left,p-1,target);
        }
        else return nums[p];
    }

    public void swap(int nums[],int i,int j){
        int c=nums[i];
        nums[i]=nums[j];
        nums[j]=c;
    }
}