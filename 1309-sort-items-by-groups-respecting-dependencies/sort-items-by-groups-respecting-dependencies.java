class Solution {
    public int[] sortItems(int n, int m, int[] grp, List<List<Integer>> bItems) {
        int numGrps = m;

        for (int idx = 0; idx < n; idx++) {
            if (grp[idx] == -1) {
                grp[idx] = numGrps++;
            }
        }

        List<Integer>[] itemsAdj = new ArrayList[n];
        List<Integer>[] grpsAdj = new ArrayList[numGrps];
        int[] itemsIn = new int[n];
        int[] grpsIn = new int[numGrps];

        fill(itemsAdj);
        fill(grpsAdj);

        for (int v = 0; v < n; v++) {
            for (int u : bItems.get(v)) {
                itemsAdj[u].add(v);
                itemsIn[v]++;

                if (grp[u] == grp[v])
                    continue;
                
                grpsAdj[grp[u]].add(grp[v]);
                grpsIn[grp[v]]++;
            }
        }

        List<Integer> items = topo(itemsAdj, itemsIn);
        if (items.isEmpty()) return new int[] {};

        List<Integer> grps = topo(grpsAdj, grpsIn);
        if (grps.isEmpty()) return new int[] {};

        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int it : items)
            map.computeIfAbsent(grp[it], _ -> new ArrayList<>()).add(it);
        
        List<Integer> list = new ArrayList<>();
        for (int g : grps) {
            if (map.containsKey(g)) 
                list.addAll(map.get(g));
        }

        int[] res = new int[list.size()];
        for (int i = 0; i < list.size(); i++) 
            res[i] = list.get(i);

        return res;
    }

    private List<Integer> topo (List<Integer>[] adj, int[] in) {
        int n = in.length;
        List<Integer> vis = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (in[i] == 0) queue.offer(i);
        }

        while (!queue.isEmpty()) {
            int u = queue.poll();
            vis.add(u);

            for (int v : adj[u]) {
                if (--in[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        return vis.size() == n ? vis : new ArrayList<>();
    }

    private void fill(List<Integer>[] adj) {
        for (int idx = 0; idx < adj.length; idx++) {
            adj[idx] = new ArrayList<>();
        }
    }
}