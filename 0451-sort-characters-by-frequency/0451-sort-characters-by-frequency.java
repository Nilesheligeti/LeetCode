class Solution {
    public String frequencySort(String s) {
        Map<Character,Integer>freq=new HashMap<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq.put(ch,freq.getOrDefault(ch,0)+1);
        }

        List<Map.Entry<Character,Integer>>ls=new ArrayList<>(freq.entrySet());
        
        ls.sort((a,b)->b.getValue()-a.getValue());

        StringBuilder sb=new StringBuilder();
        for(Map.Entry<Character,Integer>en:ls){
            for(int i=0;i<en.getValue();i++)
                sb.append(en.getKey());
        }

        return sb.toString();
        

    }
}