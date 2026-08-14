class Solution {
    public int maximumLengthSubstring(String s) {
        int cnt[]=new int[26];

        int len=0;
        int l=0;
        for(int r=0;r<s.length();r++){
            cnt[s.charAt(r)-'a']++;

            while(cnt[s.charAt(r)-'a']>2){
                cnt[s.charAt(l)-'a']--;
                l++;
            }
            len=Math.max(len,r-l+1);
        }

        return len;
    }
}