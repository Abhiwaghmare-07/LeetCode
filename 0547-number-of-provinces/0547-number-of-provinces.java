class Solution {
    public void dfs(int v,int[][] isConnected,boolean[] vis){
        vis[v]=true;
        for(int i=0;i<isConnected.length;i++){
            if(isConnected[v][i]==1 && vis[i]==false){
                dfs(i,isConnected,vis);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        int count=0;
        boolean[] vis=new boolean[n];
        for(int i=0;i<n;i++){
            if(vis[i]==false){
                dfs(i,isConnected,vis);
                count++;
            }
        }
        return count;
    }
}