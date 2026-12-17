class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] leftSame = new int[n];
        leftSame[1] = 1;
        int ans = Math.min(n, 3);

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                leftSame[i] = leftSame[i - 1] + 1;
            } else {
                leftSame[i] = 1;
            }
            ans = Math.max(ans, Math.min(n, leftSame[i] + 2));
        }

        int[] rightSame = new int[n];
        rightSame[n - 2] = 1;
        ans = Math.max(ans, Math.min(n, rightSame[n - 2] + 2));

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                rightSame[i] = rightSame[i + 1] + 1;
            } else {
                rightSame[i] = 1;
            }
            ans = Math.max(ans, Math.min(n, rightSame[i] + 2));
        }

        for (int i = 1; i < n - 1; i++) {
            int diff = nums[i + 1] - nums[i - 1];
            if (diff % 2 == 0) {
                int d = diff / 2;

                int leftSteps = 1;
                if (i >= 2 && nums[i - 1] - nums[i - 2] == d) {
                    leftSteps = leftSame[i - 1] + 1;
                }

                int rightSteps = 1;
                if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                    rightSteps = rightSame[i + 1] + 1;
                }

                ans = Math.max(ans, Math.min(n, leftSteps + rightSteps + 1));
            }
        }

        return ans;
    }
}