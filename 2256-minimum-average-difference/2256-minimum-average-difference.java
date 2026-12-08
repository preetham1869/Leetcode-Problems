class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0, left = 0, min = Long.MAX_VALUE;
        int ans = 0, n = nums.length;
        for (int x : nums) sum += x;
        for (int i = 0; i < n; i++) {
            left += nums[i];
            long a = left / (i + 1);
            long b = (i == n - 1) ? 0 : (sum - left) / (n - i - 1);
            long d = Math.abs(a - b);
            if (d < min) {
                min = d;
                ans = i;
            }
        }
        return ans;
    }
}