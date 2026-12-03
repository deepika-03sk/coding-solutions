class Solution {

    boolean isSafe(int node, int col, int[] color,
                   ArrayList<ArrayList<Integer>> adj) {

        for (int x : adj.get(node)) {
            if (color[x] == col) {
                return false;
            }
        }

        return true;
    }

    boolean solve(int node, int V, int m, int[] color,
                  ArrayList<ArrayList<Integer>> adj) {

        if (node == V) {
            return true;
        }

        for (int col = 1; col <= m; col++) {

            if (isSafe(node, col, color, adj)) {

                color[node] = col;

                if (solve(node + 1, V, m, color, adj)) {
                    return true;
                }

                color[node] = 0;
            }
        }

        return false;
    }

    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {

        int V = adj.size();
        int[] color = new int[V];

        return solve(0, V, m, color, adj);
    }
}