import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        List<List<Integer>> adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build undirected graph of index swaps
        for (List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        char[] ans = new char[n];

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                List<Integer> indices = new ArrayList<>();
                dfs(i, adj, visited, indices);

                // Collect characters in this connected component
                List<Character> chars = new ArrayList<>(indices.size());
                for (int idx : indices) {
                    chars.add(s.charAt(idx));
                }

                // Sort indices and characters independently
                Collections.sort(indices);
                Collections.sort(chars);

                // Place smallest characters at smallest indices
                for (int k = 0; k < indices.size(); k++) {
                    ans[indices.get(k)] = chars.get(k);
                }
            }
        }

        return new String(ans);
    }

    private void dfs(int node, List<List<Integer>> adj, boolean[] visited, List<Integer> indices) {
        visited[node] = true;
        indices.add(node);
        for (int next : adj.get(node)) {
            if (!visited[next]) {
                dfs(next, adj, visited, indices);
            }
        }
    }
}