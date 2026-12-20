class Solution {
    public int shortestPathLength(int[][] graph) {

        int n = graph.length;

        int target = (1 << n) - 1;

        Queue<int[]> q = new LinkedList<>();

        boolean[][] vis = new boolean[n][1 << n];

        for (int i = 0; i < n; i++) {

            int mask = (1 << i);

            q.add(new int[]{i, mask, 0});

            vis[i][mask] = true;
        }

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int node = curr[0];
            int mask = curr[1];
            int dist = curr[2];

            if (mask == target) {
                return dist;
            }

            for (int adj : graph[node]) {

                int newMask = mask | (1 << adj);

                if (!vis[adj][newMask]) {

                    vis[adj][newMask] = true;

                    q.add(new int[]{adj, newMask, dist + 1});
                }
            }
        }

        return -1;
    }
}