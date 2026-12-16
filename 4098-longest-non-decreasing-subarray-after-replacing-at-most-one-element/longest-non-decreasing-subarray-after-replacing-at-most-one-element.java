class Solution {

    public int longestSubarray(int[] arr) {
        int n = arr.length;
        if (n <= 2) return n;

        int[] L = new int[n], R = new int[n];
        L[0] = 1;

        for (int i = 1; i < n; i++) L[i] = arr[i] >= arr[i - 1] ? L[i - 1] + 1 : 1;
    
        R[n - 1] = 1;
        for (int i = n - 2; i > -1; i--) R[i] = arr[i] <= arr[i + 1] ? R[i + 1] + 1 : 1;

        int res = Math.max(R[1] + 1, L[n - 2] + 1);

        for (int i = 1; i < n - 1; i++) {
            res = Math.max(res, Math.max(L[i - 1], R[i + 1]) + 1);
            if (arr[i - 1] <= arr[i + 1])
                res = Math.max(res, Math.min(L[i - 1] + 1 + R[i + 1], n));
        }

        return res;
    }

}