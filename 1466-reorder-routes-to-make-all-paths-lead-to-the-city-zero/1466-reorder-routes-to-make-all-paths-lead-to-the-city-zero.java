class Solution {
    public int minReorder(int n, int[][] connections) {
        List<int[]>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : connections) {
            graph[edge[0]].add(new int[]{edge[1], 1});
            graph[edge[1]].add(new int[]{edge[0], 0});
        }

        return dfs(0, -1, graph);
    }

    public int dfs(int node, int parent, List<int[]>[] graph) {
        int count = 0;

        for (int[] next : graph[node]) {
            int neighbor = next[0];

            if (neighbor != parent) {
                count += next[1];
                count += dfs(neighbor, node, graph);
            }
        }

        return count;
    }
}