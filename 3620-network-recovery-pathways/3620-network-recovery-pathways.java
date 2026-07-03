import java.util.*;

class Solution {

    static class Edge {
        int to;
        int cost;

        Edge(int t, int c) {
            to = t;
            cost = c;
        }
    }

    public int findMaxPathScore(int[][] edges, boolean[] online, long k) {
        int n = online.length;

        ArrayList<Edge>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++)
            graph[i] = new ArrayList<>();

        int[] indegree = new int[n];
        ArrayList<Integer> costs = new ArrayList<>();

        for (int[] e : edges) {
            graph[e[0]].add(new Edge(e[1], e[2]));
            indegree[e[1]]++;
            costs.add(e[2]);
        }

        if (costs.isEmpty())
            return -1;

        // Topological order
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        int[] topo = new int[n];
        int idx = 0;

        while (!q.isEmpty()) {
            int u = q.poll();
            topo[idx++] = u;

            for (Edge e : graph[u]) {
                if (--indegree[e.to] == 0)
                    q.offer(e.to);
            }
        }

        Collections.sort(costs);

        ArrayList<Integer> unique = new ArrayList<>();
        for (int c : costs) {
            if (unique.isEmpty() || unique.get(unique.size() - 1) != c)
                unique.add(c);
        }

        int lo = 0, hi = unique.size() - 1;
        int ans = -1;

        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            int limit = unique.get(mid);

            if (check(limit, graph, topo, online, k)) {
                ans = limit;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        return ans;
    }

    private boolean check(int limit,
                          ArrayList<Edge>[] graph,
                          int[] topo,
                          boolean[] online,
                          long k) {

        int n = graph.length;
        long INF = Long.MAX_VALUE / 4;

        long[] dp = new long[n];
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int u : topo) {

            if (dp[u] == INF)
                continue;

            if (u != 0 && u != n - 1 && !online[u])
                continue;

            for (Edge e : graph[u]) {

                if (e.cost < limit)
                    continue;

                int v = e.to;

                if (v != 0 && v != n - 1 && !online[v])
                    continue;

                if (dp[u] + e.cost < dp[v]) {
                    dp[v] = dp[u] + e.cost;
                }
            }
        }

        return dp[n - 1] <= k;
    }
}