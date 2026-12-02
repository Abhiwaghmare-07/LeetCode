class Solution {

    int[] parent;
    int[] size;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        if (size[rootA] < size[rootB]) {
            parent[rootA] = rootB;
            size[rootB] += size[rootA];
        } else {
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
    }

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        List<List<Integer>> groups = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            groups.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            int root = find(i);
            groups.get(root).add(i);
        }

        char[] result = s.toCharArray();

        for (List<Integer> group : groups) {

            if (group.isEmpty()) {
                continue;
            }

            char[] chars = new char[group.size()];

            for (int i = 0; i < group.size(); i++) {
                chars[i] = s.charAt(group.get(i));
            }

            Arrays.sort(chars);
            Collections.sort(group);

            for (int i = 0; i < group.size(); i++) {
                result[group.get(i)] = chars[i];
            }
        }

        return new String(result);
    }
}