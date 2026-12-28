
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        boolean[] vis = new boolean[n];

        for(int i = 0; i < n; i++) {
            if(lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int cover = 0;

        for(int i = 0; i < n; i++) {
            cover += diff[i];

            if(cover > 0) {
                vis[i] = true;
            }
        }

        int ans = 0;

        for(int i = 0; i < n; i++) {
            if(!vis[i]) {
                ans++;

                int pos = Math.min(n - 1, i + 1);

                for(int j = Math.max(0, pos - 1); j <= Math.min(n - 1, pos + 1); j++) {
                    vis[j] = true;
                }
            }
        }

        return ans;
    }
}

