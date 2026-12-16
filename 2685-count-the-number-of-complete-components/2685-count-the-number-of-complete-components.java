class Solution {
    public void dfs(int v, List<List<Integer>> adj,boolean[] vis,List<Integer> li){
        vis[v]=true;
        li.add(v);
        for(int ad:adj.get(v)){
            if(vis[ad]==false){
                dfs(ad,adj,vis,li);
            }
        }
    }
    public int countCompleteComponents(int n, int[][] edges) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] vis=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
            List<Integer> li=new ArrayList<>();
            dfs(i,adj,vis,li);
            int vertices=li.size();
            int edgeCount=0;
            for(int node:li){
                edgeCount += adj.get(node).size();
            }
            edgeCount = edgeCount / 2;
            if(edgeCount == vertices * (vertices - 1) / 2) {
                    count++;
                }
            }

        }
        return count;

    }
}