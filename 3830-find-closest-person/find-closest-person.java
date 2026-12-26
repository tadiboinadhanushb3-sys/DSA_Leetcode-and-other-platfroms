class Solution {
    public int findClosest(int x, int y, int z) {
        int k=Math.abs(x-z);
        int j=Math.abs(y-z);
        if(k<j)
        {
            return 1;
        }
        else if(k==j)
        {
            return 0;
        }
        else
        {
            return 2;
        }
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna