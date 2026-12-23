class Solution {
    public long appealSum(String s) {
        int[] a = new int[128];
        Arrays.fill(a, -1);
        long res = 0, cur = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (a[c] == -1)
                cur += i + 1;
            else 
                cur += i - a[c];

            res += cur;
            a[c] = i;
        }

        return res;
    }
}


/**

a 
1
ab
3
abb
4


 */