class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>>graph=new ArrayList<>();

        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            int v1=edges[i][0];
            int v2=edges[i][1];

            graph.get(v1).add(v2);
            graph.get(v2).add(v1);
        }

        boolean visited[]=new boolean[n];

        return Path(visited,source,destination,graph);
    }


    boolean Path(boolean[] visited,int src,int dest,List<List<Integer>>graph){
        if(src==dest)return true;

        visited[src]=true;

        for(int i=0;i<graph.get(src).size();i++){
            int neighbour=graph.get(src).get(i);

            if(!visited[neighbour]){
                if(Path(visited,neighbour,dest,graph))return true;
            }
        }
        return false;
    }
}