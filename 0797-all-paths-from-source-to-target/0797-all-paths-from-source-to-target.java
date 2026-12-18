class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>>ans=new ArrayList<>();
        int n=graph.length;
        boolean visited[]=new boolean[n];
        List<Integer>curr=new ArrayList<>();

        curr.add(0);
        AllPaths(graph,0,n,visited,curr,ans);
        return ans;
    }

    void AllPaths(int[][] graph,int currNode,int n,boolean[] visited,List<Integer>curr,List<List<Integer>>ans){
        if(currNode==n-1){
            ans.add(new ArrayList<>(curr));
            return;
        }

        if(visited[currNode])return;
        
        visited[currNode]=true;

        for(int i:graph[currNode]){
            curr.add(i);
            AllPaths(graph,i,n,visited,curr,ans);
            curr.remove(curr.size()-1);
        }

        visited[currNode]=false;
    }
}