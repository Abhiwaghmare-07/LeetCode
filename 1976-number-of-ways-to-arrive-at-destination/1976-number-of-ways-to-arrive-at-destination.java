class Solution {
    public int countPaths(int n, int[][] roads) {
        ArrayList<ArrayList<long[]>> graph=new ArrayList<>();

        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }

        for(int[] arr:roads){
            int u=arr[0];
            int v=arr[1];
            int d=arr[2];

            graph.get(u).add(new long[]{v,d});
            graph.get(v).add(new long[]{u,d});
        }

        long[] dist=new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);

        int[] ways=new int[n];

        PriorityQueue<long[]> pq=new PriorityQueue<>((a,b)->Long.compare(a[1],b[1]));

        int mod = 1000000007;

        dist[0]=0;
        ways[0]=1;

        pq.add(new long[]{0,0});

        while(!pq.isEmpty()){
            long[] val=pq.poll();

            int dest=(int)val[0];
            long d=val[1];

            if(d>dist[dest]) continue;

            for(long[] adj:graph.get(dest)){
                int v=(int)adj[0];
                long di=adj[1];

                long newDist = d + di;

                if (newDist < dist[v]) {

                    dist[v] = newDist;
                    ways[v] = ways[dest];

                    pq.add(new long[]{v, newDist});

                } else if (newDist == dist[v]) {

                    ways[v] = (ways[v] + ways[dest]) % mod;
                }
            }
        }

        return ways[n-1];
    }
}