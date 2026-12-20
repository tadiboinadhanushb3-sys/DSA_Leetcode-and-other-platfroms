class Solution {
    public int smallestIndex(int[] nums) {
        int k1=-1;
        
        for(int i=0;i<nums.length;i++)
        {
            int k=nums[i];
            int s=0;
            while(k!=0)
            {
                int d=k%10;
                s+=d;
                k=k/10;

            }
            if(i==s)
            {
                k1=i;
                break;
            }

        }
        return k1;

        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna