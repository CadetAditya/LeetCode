
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];

        long sum = 0;

        for (int i = 0; i < n; i++) {
            sum += nums[i];
            prefix[i] = sum;
        }

        int ans = -1;
        long min = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            long leftAvg = prefix[i] / (i + 1);

            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = (sum - prefix[i]) / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
