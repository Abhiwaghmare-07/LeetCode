class Solution {
    public boolean dfs(int i, int[][] graph, int[] color) {
        for(int ad : graph[i]) {
            if(color[ad] == -1) {
                color[ad] = 1 - color[i];

                if(!dfs(ad, graph, color)) {
                    return false;
                }
            }
            else if(color[ad] == color[i]) {
                return false;
            }
        }
        return true;
    }

    public boolean isBipartite(int[][] graph) {
        int n = graph.length;

        int[] color = new int[n];
        Arrays.fill(color, -1);

        for(int i = 0; i < n; i++) {
            if(color[i] == -1) {
                color[i] = 0;

                if(!dfs(i, graph, color)) {
                    return false;
                }
            }
        }
        return true;
    }
}