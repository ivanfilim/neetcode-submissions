class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (edges.length != n - 1) {
            return false;
        }
        Map<Integer, Set<Integer>> adj = new HashMap<>();
        for (int[] edge: edges) {
            adj.computeIfAbsent(
                edge[0],
                k -> new HashSet<>()
            ).add(edge[1]);
            adj.computeIfAbsent(
                edge[1],
                k -> new HashSet<>()
            ).add(edge[0]);
        }
        boolean[] visited = new boolean[n];
        visit(0, adj, visited);
        return allTrue(visited);
    }

    private static boolean allTrue(boolean[] arr) {
        for (boolean bool: arr) {
            if (!bool) {
                return false;
            }
        }
        return true;
    }

private void visit(int v,
                   Map<Integer, Set<Integer>> adj,
                   boolean[] visited) {

    visited[v] = true;

    for (int neighbor : adj.getOrDefault(v, Collections.emptySet())) {
        if (!visited[neighbor]) {
            visit(neighbor, adj, visited);
        }
    }
}
}
