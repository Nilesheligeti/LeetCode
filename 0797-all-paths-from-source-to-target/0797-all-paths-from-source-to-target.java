class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>>ans=new ArrayList<>();
        List<Integer>ls=new ArrayList<>();
        int n=graph.length;
        boolean visited[]=new boolean[n];
        ls.add(0);
        AllPath(graph,0,n,visited,ls,ans);
        return ans;
    }

    void AllPath(int[][] graph,int currNode,int n,boolean []visited,List<Integer>ls,List<List<Integer>>ans){
        if(currNode==n-1){
            ans.add(new ArrayList<>(ls));
            return;
        }
        
        if(visited[currNode])return;

        visited[currNode]=true;

        for(int i:graph[currNode]){
            ls.add(i);
            AllPath(graph,i,n,visited,ls,ans);
            ls.remove(ls.size()-1);
        }

        visited[currNode]=false;
    }
}