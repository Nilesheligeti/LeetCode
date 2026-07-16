class Solution {
    public int getSum(int a, int b) {
        int withoutcarry=a^b;
        int withcarry=(a&b)<<1;
        return withoutcarry+withcarry;
    }
}