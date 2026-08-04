class Solution {
    public boolean isIsomorphic(String s, String t) {
        Map<Character,Character>mp=new HashMap<>();
        Map<Character,Character>rev=new HashMap<>();

        for(int i=0;i<s.length();i++){
            char ch1=s.charAt(i);
            char ch2=t.charAt(i);

            if(mp.containsKey(ch1)){
                if(mp.get(ch1)!=ch2)return false;
            }
            else{
                if(rev.containsKey(ch2))return false;
                else {
                    mp.put(ch1,ch2);
                    rev.put(ch2,ch1);
                }
            }
            
        }return true;
    }
}