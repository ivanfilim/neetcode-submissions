class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (edges.length != n - 1) {
            return false;
        }
        Map<Integer, Set<Integer>> neighbors = new HashMap<>();
        for (int[] edge: edges) {
            neighbors.computeIfAbsent(
                edge[0],
                k -> new HashSet<>()
            ).add(edge[1]);
            neighbors.computeIfAbsent(
                edge[1],
                k -> new HashSet<>()
            ).add(edge[0]);
        }
        // 0 - not yet visited, 1 - in the current path, 2 - visited, no cycle
        int[] state = new int[n];
        return visit(0, -1, neighbors, state) && Arrays.stream(state).allMatch(i -> i == 2);
    }

    private boolean visit(int v, int parent, Map<Integer, Set<Integer>> neighbors, int[] state) {
        if (state[v] == 1) {
            return false;
        } else if (state[v] == 2) {
            return true;
        }
        state[v] = 1;
        for (int neighbor: neighbors.getOrDefault(v, Collections.emptySet())) {
            if (neighbor == parent) {
                continue;
            }
            if (!visit(neighbor, v, neighbors, state)) {
                return false;
            }
        }
        state[v] = 2;
        return true;
    }
}
