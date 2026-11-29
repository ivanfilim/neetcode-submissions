class Solution {
    public int countComponents(int n, int[][] edges) {
        final Map<Integer, Set<Integer>> adj = new HashMap<>();
        for (int[] edge : edges) {
            adj.computeIfAbsent(
                edge[0],
                k -> new HashSet<>()
            ).add(edge[1]);
            adj.computeIfAbsent(
                edge[1],
                k -> new HashSet<>()
            ).add(edge[0]);
        }
        final Set<Integer> visited = new HashSet<>();
        final Set<Integer> unvisited = new HashSet<>();
        for (int i = 0; i < n; ++i) {
            unvisited.add(i);
        }
        int counter = 0;
        final Deque<Integer> deque = new ArrayDeque<>();
        while (unvisited.size() > 0) {
            ++counter;
            final int curr = unvisited.stream().findFirst().orElseThrow();
            unvisited.remove(curr);
            visited.add(curr);
            deque.addLast(curr);
            while (!deque.isEmpty()) {
                final int vertex = deque.removeFirst();
                final Set<Integer> neighbours = adj.getOrDefault(
                    vertex,
                    Collections.emptySet()
                );
                for (int neighbour : neighbours) {
                    if (visited.contains(neighbour)) {
                        continue;
                    }
                    unvisited.remove(neighbour);
                    visited.add(neighbour);
                    deque.addLast(neighbour);
                }
            }
        }
        return counter;
    }
}
