class Solution {
    int[] parent;
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        boolean[] result = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int u = find(requests[i][0]);
            int v = find(requests[i][1]);
            if (u == v) {
                result[i] = true;
                continue;
            }
            boolean possible = true;
            for (int[] r : restrictions) {
                int x = find(r[0]);
                int y = find(r[1]);
                if ((x == u && y == v) || (x == v && y == u)) {
                    possible = false;
                    break;
                }
            }
            if (possible) {
                parent[u] = v;
                result[i] = true;
            }
        }
        return result;
    }
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}
