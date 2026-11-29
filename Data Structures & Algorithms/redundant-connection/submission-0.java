class Solution {
    private int[] parents;
    private int[] rank;

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        this.parents = new int[n + 1];
        this.rank = new int[n + 1];
        for (int i = 0; i <= n; ++i) {
            parents[i] = i;
            rank[i] = 1;
        }
        for (int[] edge : edges) {
            if (!union(edge[0], edge[1])) {
                return edge;
            }
        }
        throw new IllegalStateException();
    }
    
    private int find(int v) {
        if (v != parents[v]) {
            parents[v] = find(parents[v]);
        }
        return parents[v];
    }

    private boolean union(int v1, int v2) {
        int parent1 = find(v1);
        int parent2 = find(v2);
        if (parent1 == parent2) {
            return false;
        }
        if (rank[parent1] > rank[parent2]) {
            parents[parent2] = parent1;
            rank[parent1] += rank[parent2];
        } else {
            parents[parent1] = parent2;
            rank[parent2] += rank[parent1];
        }
        return true;
    }
}
