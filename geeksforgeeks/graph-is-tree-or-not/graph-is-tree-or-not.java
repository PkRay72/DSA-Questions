class Solution {
    public boolean isTree(int V, int[][] edges) {
        // code here
        ArrayList<ArrayList<Integer>> adj= new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];
            
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        if(edges.length!=V-1){
            return false;
        }
        for(int[] edge:edges){
            if(edge[0]==edge[1]){
                return false;
            }
        }
        boolean[] visited=new boolean[V];
        if(!dfs(0,1,adj,visited)){
            return false;
        }
        for(int i=0;i<V;i++){
            if(!visited[i]){
                return false;
            }
        }
        return true;
    }
    private boolean dfs(int u,int parent,ArrayList<ArrayList<Integer>>adj,boolean[] visited){
        visited[u]=true;
        for(int v:adj.get(u)){
            if(!visited[v]){
                if(!dfs(v,u,adj,visited)){
                    return false;
                }
            }else if(v!=parent){
                return false;
            }
        }
        return true;
    }
}