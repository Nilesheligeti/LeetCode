class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int sl=s.length;
        int gl=g.length;
        int cnt=0;

        int i=0,j=0;
        Arrays.sort(g);
        Arrays.sort(s);
        while(j<gl && i<sl){
            if(s[i]>=g[j]){
                cnt++;
                i++;
                j++;
            }
            else i++;
        }
        return cnt;
    }
}