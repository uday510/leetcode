class Solution {
    public int minimumBuckets(String hamsters) {
        char[] s = hamsters.toCharArray();
        int n = s.length, cnt = 0;

        for (int i = 0; i < n; i++) {
            char c = s[i];
            if (c != 'H') continue;
            if (i > 0 && s[i - 1] == 'B') continue;

            if (i + 1 < n && s[i + 1] == '.') {
                s[i + 1] = 'B';
                cnt++;
            } else if (i - 1 >= 0 && s[i - 1] == '.') {
                cnt++;
            } else {
                System.out.println(i);
                return - 1;
            }
        }

        return cnt;
    }
}

/**
prefer R, L 

 */