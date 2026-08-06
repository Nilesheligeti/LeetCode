class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int n = gas.length;

        /*

        THIS CODE IS CORRECT ONLY BUT GIVES TLE

        for (int i = 0; i < n; i++) {

            int tank = 0;
            int cnt = 0;
            int j = i;

            while (cnt < n) {
                int gain = gas[j % n] - cost[j % n];
                tank += gain;
                if (tank < 0)
                    break;
                j++;
                cnt++;
            }
            if (cnt == n)
                return i;
        }
        return -1;
        
        */


            int tank = 0;
            int total=0;
            
            int st=0;
            

            for(int i=0;i<n;i++) {
                int gain = gas[i] - cost[i];
                tank += gain;
                total += gain;
                if (tank < 0){
                    st=i+1;
                    tank=0;
                }
                    
            }
            return (total>=0)?st:-1;

    }
}