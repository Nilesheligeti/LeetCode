class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
       // int i=0,j=0;

       int cnt[]=new int[26];
       int l=0;
        int ans=0;
        int maxfreq=0;
       for(int r=0;r<n;r++){
            cnt[s.charAt(r)-'A']++;
             maxfreq=Math.max(maxfreq,cnt[s.charAt(r)-'A']);

            int rep=(r-l+1)-maxfreq;
            if(rep>k){
                cnt[s.charAt(l)-'A']--;
                l++;
            }

            ans=Math.max(ans,r-l+1);

       }
       return ans;
        
    }
}