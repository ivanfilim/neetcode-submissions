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
        return visit(0, -1, adj, visited) && allTrue(visited);
    }

    private static boolean allTrue(boolean[] arr) {
        for (boolean bool: arr) {
            if (!bool) {
                return false;
            }
        }
        return true;
    }

    private boolean visit(int v, int parent, Map<Integer, Set<Integer>> adj, boolean[] visited) {
        if (visited[v]) {
            return false;
        }
        visited[v] = true;
        for (int neighbor: adj.getOrDefault(v, Collections.emptySet())) {
            if (neighbor == parent) {
                continue;
            }
            if (!visit(neighbor, v, adj, visited)) {
                return false;
            }
        }
        return true;
    }
}
