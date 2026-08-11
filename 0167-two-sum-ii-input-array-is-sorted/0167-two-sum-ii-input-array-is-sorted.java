class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        int l=1,n=numbers.length,r=n;
        while(l<r){
            int sum=numbers[l-1]+numbers[r-1];
            if(sum==target)return new int[]{l,r};
            else if(sum>target)r--;
            else l++;
        }
        return new int[]{-1,-1};
        
    }
}