class Solution {
    public long gcdSum(int[] nums) {
        int n=nums.length;

        int prefix[]=new int [n];
        int max=0;
        for(int i=0;i<n;i++){
            max=Math.max(max,nums[i]);
            prefix[i]=gcd(max,nums[i]);
        }
        
        Arrays.sort(prefix);
        long ans=0;
        int left=0,right=n-1;
        while(left<right){
            int x=gcd(prefix[left],prefix[right]);
            left++;
            right--;
            ans+=x;
        }
        return ans;
    }


    public int gcd(int a,int b){
        if(b==0)return a;
        return gcd(b,a%b);
    }
}