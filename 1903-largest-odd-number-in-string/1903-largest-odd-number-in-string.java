class Solution {
    public String largestOddNumber(String num) {
        int n=num.length();
        int i=n-1;
        int ind=-1;
        while(i>=0){
            char ch=num.charAt(i);
            if((ch-'0')%2!=0){
                ind=i;
                break;
            }
            i--;
        }

         i=0;
        while(i<ind && num.charAt(i)=='0')i++;
        return num.substring(i,ind+1);
    }
}