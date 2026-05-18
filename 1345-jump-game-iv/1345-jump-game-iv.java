class Solution {
    public int minJumps(int[] arr) {
        
        int n = arr.length;
        
        // already at last index
        if(n == 1) return 0;

        // store all indices for same values
        Map<Integer, List<Integer>> map = new HashMap<>();

        for(int i = 0; i < n; i++) {
            map.putIfAbsent(arr[i], new ArrayList<>());
            map.get(arr[i]).add(i);
        }

        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[n];

        q.offer(0);
        visited[0] = true;

        int steps = 0;

        while(!q.isEmpty()) {

            int size = q.size();

            for(int k = 0; k < size; k++) {

                int curr = q.poll();

                // reached last index
                if(curr == n - 1) {
                    return steps;
                }

                // i + 1
                if(curr + 1 < n && !visited[curr + 1]) {
                    visited[curr + 1] = true;
                    q.offer(curr + 1);
                }

                // i - 1
                if(curr - 1 >= 0 && !visited[curr - 1]) {
                    visited[curr - 1] = true;
                    q.offer(curr - 1);
                }

                // same value jumps
                if(map.containsKey(arr[curr])) {

                    for(int next : map.get(arr[curr])) {

                        if(!visited[next]) {
                            visited[next] = true;
                            q.offer(next);
                        }
                    }

                    // important optimization
                    map.remove(arr[curr]);
                }
            }

            steps++;
        }

        return -1;
    }
}