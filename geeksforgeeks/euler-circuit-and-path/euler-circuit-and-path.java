class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n=adj.size();
        int start=-1;
        int oddCount=0;
        
        for(int i=0;i<n;i++){
            int deg=adj.get(i).size();
            if(deg>0 && start==-1){
                start=i;
            }
            if((deg & 1)!=0){
                oddCount++;
            }
        }
        if(start==-1){
            return 2;
        }
        boolean[] visited = new boolean[n];
        dfs(start,adj,visited);
        
        for(int i=0;i<n;i++){
            if(!adj.get(i).isEmpty() && !visited[i]){
                return 0;
            }
        }
        if(oddCount==0){
            return 2;
        }else if(oddCount==2){
            return 1;
        }else{
            return 0;
        }
    }
        private void dfs(int u,ArrayList<ArrayList<Integer>> adj,boolean[] visited){
            visited[u]=true;
            for(int v:adj.get(u)){
                if(!visited[v]){
                    dfs(v,adj,visited);
                }
            }
        }
    
}