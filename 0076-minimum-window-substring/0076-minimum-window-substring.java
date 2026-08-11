class Solution {
    public String minWindow(String s, String t) {
        

        String res="";

        if(t.length()>s.length())return res;

        int[] cnt_t=new int[128];

        for(int i=0;i<t.length();i++){
            cnt_t[t.charAt(i)]++;
        }

        int[] cnt_s=new int[128];
        int l=0;
        int len=Integer.MAX_VALUE;


        for(int r=0;r<s.length();r++){
            cnt_s[s.charAt(r)]++;

            while(l<=r && check(cnt_s,cnt_t)){
                
                if((r-l+1)<len){
                    len=r-l+1;
                    res=s.substring(l,r+1);
                }
                cnt_s[s.charAt(l)]--;
                l++;
            }
            

        }
        
        return res;
    }

    public boolean check(int [] cnt_s,int [] cnt_t){
        for(int i=0;i<128;i++){
            if(cnt_s[i]<cnt_t[i])return false;
        }
        return true;
    }
}