class DSU {
    Map<Integer, Integer> parentOf;
    int groups = 0;
    
    public DSU () {
        this.parentOf = new HashMap<>();
    }

    void addNode(int node) {
        if (this.parentOf.containsKey(node)) return;
        parentOf.put(node, node);
        groups++;
    }

    int parentFor(int node) {
        int p = this.parentOf.get(node);
        if (p == node) return node;

        int root = parentFor(p);
        this.parentOf.put(node, root);
        return root;
    }

    boolean union(int a, int b) {
        int rootA = this.parentFor(a);
        int rootB = this.parentFor(b);

        if (rootA == rootB) return false; // already in one group
        // Otherwise merge roots.
        this.parentOf.put(rootA, rootB);
        this.groups--;
        return true;
    }
}
class Solution {
    public int findCircleNum(int[][] isConnected) {
        int count = 0;
        int n = isConnected.length;
        DSU dsu = new DSU();

        for (int i = 0; i < n; i++) {
            dsu.addNode(i);
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i !=j && isConnected[i][j] == 1) {
                    // it's an edge from i to j
                    // perform union on these 
                    dsu.union(i, j);
                }
            }
        }
        return dsu.groups;
    }
}