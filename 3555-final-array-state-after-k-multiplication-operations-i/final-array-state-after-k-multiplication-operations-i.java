
class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {

        for (int i = 0; i < k; i++) {
            int m=0;

            for (int j = 1; j < nums.length; j++) {
                if (nums[j] < nums[m]) {
                    m= j;
                }
            }

            nums[m] *= multiplier;
        }

        return nums;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna