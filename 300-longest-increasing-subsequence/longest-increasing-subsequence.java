class Solution {
    public int lengthOfLIS(int[] arr) {
        int n = arr.length;
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int idx = bs(arr[i], list);
            if (idx == list.size()) 
                list.add(arr[i]);
            list.set(idx, arr[i]);
        }

        return list.size();
    }

    private int bs(int val, List<Integer> list) {
        int l = 0, r = list.size();

        while (l < r) {
            int m = ((l + r)) >> 1; 

            if (list.get(m) < val) l = m + 1;
            else r = m;
        }

        return l;
    }
}

// 0 1 2