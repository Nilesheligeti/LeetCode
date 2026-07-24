class Solution {
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        int p=players.length,t=trainers.length;
        int i=0,j=0;
        int cnt=0;
        Arrays.sort(players);
        Arrays.sort(trainers);

        while(i<p && j<t){
            if(players[i]<=trainers[j]){
                cnt++;
                i++;
                j++;
            }
            else j++;
        }
        return cnt;
    }
}