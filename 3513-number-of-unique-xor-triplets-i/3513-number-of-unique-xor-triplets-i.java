class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n=nums.length;
        if(n<3)return n;
        else return 1<<(BitLength(n));
    }

    int BitLength(int n){
        int cnt=0;
        while(n>0){
            cnt++;
            n=n>>1;
        }
        return cnt;
    }
}