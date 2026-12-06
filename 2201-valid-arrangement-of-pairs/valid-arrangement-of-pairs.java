class Solution {
    public int[][] validArrangement(int[][] pairs) {
        
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();
        List<Integer> list = new ArrayList<>();

        for (int[] p : pairs) {
            int st = p[0];
            int en = p[1];

            adj.computeIfAbsent(st, k -> new ArrayDeque<>()).add(en);
            in.put(en, in.getOrDefault(en, 0) + 1);
            out.put(st, out.getOrDefault(st, 0) + 1);
        }

        int stNode = -1;
        for (int nd : out.keySet()) {
            if (out.get(nd) == in.getOrDefault(nd, 0) + 1) {
                stNode = nd;
                break;
            }
        }

        dfs(stNode == -1 ? pairs[0][0] : stNode, adj, list);

        int[][] res = new int[list.size() - 1][2];
        int idx = 0;
        for (int i = list.size() - 1; i > 0; i--) {
            res[idx][0] = list.get(i);
            res[idx][1] = list.get(i - 1);
            idx++;
        }

        return res;
    }

    private void dfs(int node, Map<Integer, Deque<Integer>> adj, List<Integer> list) {

        Deque<Integer> nei = adj.get(node);

        while (nei != null && !nei.isEmpty()) {
            int nxt = nei.poll();
            dfs(nxt, adj, list);
        }

        list.add(node);
    }
}