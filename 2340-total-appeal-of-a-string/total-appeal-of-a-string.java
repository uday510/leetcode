class Solution {
    public long appealSum(String s) {
        int[] a = new int[128];
        Arrays.fill(a, -1);
        long res = 0, cur = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
                cur += i - a[c];

            res += cur;
            a[c] = i;
        }

        return res;
    }
}


/**

0   1   2
a   b   b
1   3    

res = 1 + 3 + 4

a 
=>a => 1
ab
=> b, ab => 2 => 1 + 2
1 + 3 

ab b
=>
  bb, abb

 */