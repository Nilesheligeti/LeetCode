class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int min=Integer.MAX_VALUE;
        int n=nums.length;

        Arrays.sort(nums);
        int closestsum=nums[0]+nums[1]+nums[2];

        for(int i=0;i<n-2;i++){
           
            int j=i+1;
            int k=n-1;

            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];

                if(sum==target)return target;
                if(Math.abs(sum-target)<Math.abs(target-closestsum)){
                    closestsum=sum;
                }
                else if(sum>target){
                    k--;
                }
                else j++;
            }

        }

        return closestsum; 
    }
}