class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        Stack<String>st=new Stack<>();
        String temp="";

        for(char ch:s.toCharArray()){
            if(ch!=' '){
                temp+=ch;
            }
            else{

                if(!temp.isEmpty()){
                st.push(temp);
                temp="";
                }
            }
        }

        st.push(temp);

        StringBuilder sb=new StringBuilder();

        while(!st.isEmpty()){
            sb.append(st.pop());
            if(st.size()>0)sb.append(" ");
        }

        return sb.toString();
    }
}