class Solution {
    public int countPrimes(int n) {


        if(n==0 || n==1 ||n==2)return 0;
       boolean arr[]=new boolean[n+1];
        arr[0]=false;
        arr[1]=false;
        for(int i=2;i<n;i++){
            arr[i]=true;
        }
        int cnt=n-2;
        for(int i=2;i*i<n;i++){
            if(arr[i]==true){
                for(int j=i*i;j<=n;j+=i){
                    if(arr[j]==true){
                        arr[j]=false;
                        cnt--;
                    }
                }
            }
        }

        /*int cnt=0;
        for(int i=2;i<=n;i++){
            if(arr[i])cnt++;
        }*/

        return cnt;
    }
}