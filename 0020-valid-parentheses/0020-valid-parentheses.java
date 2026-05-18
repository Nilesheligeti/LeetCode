class Solution {
    public boolean isValid(String s) {
        Stack<Character>st=new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('||ch=='{'||ch=='['){
                st.push(ch);
            }
            else{
                if(st.isEmpty())return false;
                else{
                    char val=st.peek();
                    st.pop();
                    if((val=='[' && ch==']') || (val=='{' && ch=='}') || (val=='(' && ch==')')){
                        continue;
                    }
                    else return false;
                }
            }


        }

        return st.isEmpty();
    }
}