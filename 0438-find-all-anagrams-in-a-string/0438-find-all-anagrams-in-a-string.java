class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer>ans=new ArrayList<>();
        
        int pattern[]=new int[26];
        int window[]=new int[26];

        for(char ch:p.toCharArray()){
            pattern[ch-'a']++;
        }

        int windowsize=p.length();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            window[s.charAt(i)-'a']++;

            if(i>=windowsize){
                window[s.charAt(i-windowsize)-'a']--;  
            }

            if(Arrays.equals(pattern,window)){
                ans.add(i-windowsize+1);
            }
        }
        return ans;
    }
}