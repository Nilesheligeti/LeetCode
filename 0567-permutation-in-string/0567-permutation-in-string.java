class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length())return false;

        int cnt_s1[]=new int[26];

        for(int i=0;i<s1.length();i++){
            cnt_s1[s1.charAt(i)-'a']++;
        }

        int cnt_s2[]=new int[26];
        int l=0;
        for(int r=0;r<s2.length();r++){
            cnt_s2[s2.charAt(r)-'a']++;
            if(r>=s1.length()){
                cnt_s2[s2.charAt(l)-'a']--;
                l++;
            }

            if(Arrays.equals(cnt_s1,cnt_s2))return true;
        }

        return false;

        

    }
}