class Solution {
    public String longestCommonPrefix(String[] strs) {
       // char[] arr=strs.toCharArray();
        Arrays.sort(strs);

        int len=201;
        for(int i=0;i<strs.length;i++){
            len=Math.min(len,strs[i].length());
        }
        String ans="";
        String first=strs[0];
        String last=strs[strs.length-1];

        for(int i=0;i<len;i++){
            if(first.charAt(i)==last.charAt(i))
                ans=ans+first.charAt(i);
            else break;
        }
        return ans;
    }
}