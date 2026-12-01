class Solution {
    public int[] getMaximumXor(int[] nums, int maximumBit) {
        int n = nums.length;
        int[] ans = new int[n];

        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }

        int mask = (1 << maximumBit) - 1;

        for (int i = n - 1; i >= 0; i--) {
            ans[n - 1 - i] = xor ^ mask;
            xor ^= nums[i];  // Remove the last element
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna