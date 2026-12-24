class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<int[]>> graph=new ArrayList<>();
         for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for(int i=0;i<flights.length;i++){
            int u=flights[i][0];
            int v=flights[i][1];
            int wt=flights[i][2];
            graph.get(u).add(new int[]{v,wt});
        }
        Queue<int[]> q=new LinkedList<>();
        int[] dist=new int[graph.size()];
        Arrays.fill(dist,Integer.MAX_VALUE);
        q.add(new int[]{src,0,-1}); //dest,cost,stops
        dist[src]=0;
        while(q.size()>0){
            int[] arr=q.poll();
            int src1=arr[0];
            int dist1=arr[1];
            int stops=arr[2];
   
            for(int[] node:graph.get(src1)){
                int v=node[0];
                int wt=node[1];
                if(dist[v]>dist1+wt && stops+1<=k){
                      dist[v]=dist1+wt;
                      q.add(new int[]{v,dist[v],stops+1});
                }
            }
        }
        if(dist[dst]==Integer.MAX_VALUE) return -1;

        return dist[dst];
    }
}