class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer>st=new Stack<>();
        int n=asteroids.length;
        for(int i=0;i<n;i++){

            if (asteroids[i] > 0) {
                st.push(asteroids[i]);
                continue;
            }

            while(!st.isEmpty() && st.peek()>0 && st.peek()<Math.abs(asteroids[i]))st.pop();

            if(!st.isEmpty() && st.peek()==Math.abs(asteroids[i])){
                st.pop();
            }
            else if(st.isEmpty() || st.peek()<0){
                st.push(asteroids[i]);
            }

        }

        //List<Integer>al=new ArrayList<>();

        int ans[]=new int[st.size()];
        int k=st.size()-1;
        while(!st.isEmpty()){
            int x=st.peek();
            ans[k]=x;
            st.pop();
            k--;
        }

        return ans;
    }
}