class Solution {
    public long subArrayRanges(int[] nums) {
        long MOD = (int) (1e9 + 7);

        int[] NSEL = getNSEL(nums);
        int[] NSER = getNSER(nums);
        int[] NGEL = getNGEL(nums);
        int[] NGER = getNGER(nums);

        long sum = 0;

        for (int i = 0; i < nums.length; i++) {
            long min = 1L*(i - NSEL[i]) * (NSER[i] - i);
            long max = 1L*(i - NGEL[i]) * (NGER[i] - i);
            
            long temp = (max - min) * (long) nums[i];

            sum += temp;
        }
        return sum;
    }
    public static int[] getNSEL(int[] array) {
        // nearest smaller element left hand side
        int n = array.length;
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            int currNum = array[i];
            if (stack.isEmpty()) {
                stack.push(i);
                ans[i] = -1;
            }
            else if (array[stack.peek()] < currNum) {
                ans[i] = stack.peek();
                stack.push(i);
            }
            else {
                while (!stack.isEmpty() && currNum <= array[stack.peek()]) {
                    stack.pop();
                }
                if (!stack.isEmpty()) {
                    ans[i] = stack.peek();
                } else {
                    ans[i] = -1;
                }
                stack.push(i);
            }
        }
        return ans;
    }

    public static int[] getNSER(int[] array) {
        // nearest smaller element right hand side
        int n = array.length;
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = n - 1; i > -1; i--) {
            int currNum = array[i];

            if (stack.isEmpty()) {
                stack.push(i);
                ans[i] = array.length;
            }
            else if (array[stack.peek()] < currNum) {
                ans[i] = stack.peek();
                stack.push(i);
            }
            else {
                while (!stack.isEmpty() && currNum < array[stack.peek()]) {
                    stack.pop();
                }
                if (!stack.isEmpty()) {
                    ans[i] = stack.peek();
                } else {
                    ans[i] = array.length;
                }
                stack.push(i);
            }
        }

        // c[71,55,82,55]
        return ans;
    }
    public static int[] getNGEL(int[] array) {
        // nearest smaller element left hand side
        int n = array.length;
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            int currNum = array[i];
            if (stack.isEmpty()) {
                stack.push(i);
                ans[i] = -1;
            }
            else if (array[stack.peek()] > currNum) {
                ans[i] = stack.peek();
                stack.push(i);
            }
            else {
                while (!stack.isEmpty() && currNum >= array[stack.peek()]) {
                    stack.pop();
                }
                if (!stack.isEmpty()) {
                    ans[i] = stack.peek();
                } else {
                    ans[i] = -1;
                }
                stack.push(i);
            }
        }
        return ans;
    }

    public static int[] getNGER(int[] array) {
        // nearest smaller element right hand side
        int n = array.length;
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = n - 1; i > -1; i--) {
            int currNum = array[i];

            if (stack.isEmpty()) {
                stack.push(i);
                ans[i] = array.length;
            }
            else if (array[stack.peek()] > currNum) {
                ans[i] = stack.peek();
                stack.push(i);
            }
            else {
                while (!stack.isEmpty() && currNum > array[stack.peek()]) {
                    stack.pop();
                }
                if (!stack.isEmpty()) {
                    ans[i] = stack.peek();
                } else {
                    ans[i] = array.length;
                }
                stack.push(i);
            }
        }

        // c[71,55,82,55]
        return ans;
    }
}