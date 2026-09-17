class Solution {
    public int maxDistance(int[] position, int m) {
        int n=position.length;
        Arrays.sort(position);
        return func(position,0,position[n-1],m);
    }

    int func(int[] position,int l,int h,int m){
        int ans=0;
        while(l<=h){
            int mid=(l+h)/2;
            if(isValid(position,m,mid)){
                ans=mid;
                l=mid+1;
            }
            else h=mid-1;
        }
        return ans;
    }

    boolean isValid(int[] position,int m,int mid){
        int prev=0;
        int r=1;
        for(int i=1;i<position.length;i++){
            if(position[i]-position[prev]>=mid){
                prev=i;
                r++;
            }
        }
        return r>=m;
    }
}