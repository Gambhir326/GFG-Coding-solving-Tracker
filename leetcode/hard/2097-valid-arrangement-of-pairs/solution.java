class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;

        int[][] res = new int[n][2];
        Map<Integer, List<Integer>> adj = new HashMap<>();

        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        // Compute adjacency list and indegrees and outdegrees
        for (int u = 0; u<n; u++) {
            adj.computeIfAbsent(
                    pairs[u][0],
                    x -> new ArrayList<>()
            ).add(pairs[u][1]);
            indegree.put(
                    pairs[u][1],
                    indegree.getOrDefault(pairs[u][1],0)+1
            );
            outdegree.put(
                    pairs[u][0],
                    outdegree.getOrDefault(pairs[u][0],0)+1
            );
        }

        int start = pairs[0][0];
        // Find the starting node as per the euler path algorithm
        for (var key : outdegree.keySet()) {
            int in = indegree.getOrDefault(key, 0);
            int out = outdegree.getOrDefault(key, 0);

            if (out-in == 1) {
                start = key;
                break;
            }
        }

        // Simply traverse the edges only once using DFS from the start node
        List<Integer> path = new ArrayList<>();
        dfs(start, adj, path);
        Collections.reverse(path);
        
        // At last create the pairs from the euler path
        for (int i = 0; i<n; i++) {
            res[i] = new int[]{path.get(i), path.get(i+1)};
        }
        return res;
    }

    private void dfs(int u, Map<Integer, List<Integer>> adj, List<Integer> path) {
        List<Integer> neighbors = adj.get(u);
        while (neighbors!=null && !neighbors.isEmpty()) {
            int v = neighbors.remove(neighbors.size() - 1);
            dfs(v, adj, path);
        }
        path.add(u);
    }
}