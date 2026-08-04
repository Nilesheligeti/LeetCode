class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character>set=new HashSet<>();
        int l=0,r=0;
        int ans=0;
        while(r<s.length()){
            char ch=s.charAt(r);
            if(!set.contains(ch)){
                r++;
                set.add(ch);
                ans=Math.max(ans,r-l);
            }
            else{
                set.remove(s.charAt(l));
                l++;
            }
        }
        return ans;
    }
}