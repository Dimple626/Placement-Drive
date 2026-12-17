class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) {
            return n;
        }

        // left[i]: length of the longest arithmetic subarray ending at i
        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // right[i]: length of the longest arithmetic subarray starting at i
        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int answer = 0;

        // Case 1: Extend an existing arithmetic subarray by changing 1 adjacent element
        for (int i = 0; i < n; i++) {
            answer = Math.max(answer, left[i]);
            if (i < n - 1) {
                answer = Math.max(answer, left[i] + 1);
            }
            if (i > 0) {
                answer = Math.max(answer, right[i] + 1);
            }
        }

        // Case 2: Replace nums[i] to bridge left[i - 1] and right[i + 1]
        for (int i = 1; i < n - 1; i++) {
            long gap = (long) nums[i + 1] - nums[i - 1];
            if (gap % 2 != 0) {
                continue;
            }

            long d = gap / 2;
            int length = 3; // Counts nums[i-1], replaced nums[i], and nums[i+1]

            if (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d) {
                length += left[i - 1] - 1; // Exclude nums[i-1] since it's already counted
            }
            if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) {
                length += right[i + 1] - 1; // Exclude nums[i+1] since it's already counted
            }

            answer = Math.max(answer, length);
        }

        return answer;
    }
}
