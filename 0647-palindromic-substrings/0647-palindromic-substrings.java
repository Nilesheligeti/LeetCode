class Solution {
    public int countSubstrings(String s) {
        int cnt=0;

        for(int i=0;i<s.length();i++){
            cnt+=center(s,i,i);
            cnt+=center(s,i,i+1);
        }
        return cnt;
    }

    public int center(String s,int l,int r){
        int cnt=0;
        while(l>=0 && r<s.length() && s.charAt(l)==s.charAt(r)){
            l--;
            r++;
            cnt++;
        }
        return cnt;
    }
}