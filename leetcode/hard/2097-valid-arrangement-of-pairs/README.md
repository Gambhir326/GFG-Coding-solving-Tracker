# Valid Arrangement of Pairs

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a  **0-indexed**  2D integer array `pairs` where `pairs[i] = [starti, endi]`. An arrangement of `pairs` is  **valid**  if for every index `i` where `1 <= i < pairs.length`, we have `endi-1 == starti`.

Return  ***any**  valid arrangement of *`pairs`.

 **Note:**  The inputs will be generated such that there exists a valid arrangement of `pairs`.

 

Original
Java
 **Example 1:** 

```
Input: pairs = [[5,1],[4,5],[11,9],[9,4]]
Output: [[11,9],[9,4],[4,5],[5,1]]
Explanation:
This is a valid arrangement since endi-1 always equals starti.
end0 = 9 == 9 = start1 
end1 = 4 == 4 = start2
end2 = 5 == 5 = start3

```

 **Example 2:** 

```
Input: pairs = [[1,3],[3,2],[2,1]]
Output: [[1,3],[3,2],[2,1]]
Explanation:
This is a valid arrangement since endi-1 always equals starti.
end0 = 3 == 3 = start1
end1 = 2 == 2 = start2
The arrangements [[2,1],[1,3],[3,2]] and [[3,2],[2,1],[1,3]] are also valid.

```

 **Example 3:** 

```
Input: pairs = [[1,2],[1,3],[2,1]]
Output: [[1,2],[2,1],[1,3]]
Explanation:
This is a valid arrangement since endi-1 always equals starti.
end0 = 2 == 2 = start1
end1 = 1 == 1 = start2

```

 

 **Constraints:** 

- 1 <= pairs.length <= 105
- pairs[i].length == 2
- 0 <= starti, endi <= 109
- starti != endi
- No two pairs are exactly the same.
- There exists a valid arrangement of pairs.

## Solution

**Language:** Java  
**Runtime:** 240 ms (beats 17.10%)  
**Memory:** 295 MB (beats 8.55%)  
**Submitted:** 2026-12-06T00:30:54.953Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/valid-arrangement-of-pairs/)