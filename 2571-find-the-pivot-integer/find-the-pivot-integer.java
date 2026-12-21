class Solution {
    public int pivotInteger(int n) {
        int l=1;
        int r=n;
        int s1=l,s2=r;
        
        while(l<r)
        {
            if(s1<s2)
            {
                l++;
                s1+=l;
            }
            else if(s2<s1)
            {
                r--;
                s2+=r;
            }
            else
            {
                l++;
                r--;
                s1+=l;
                s2+=r;
            }
        }
            if(s1==s2)
            {
                return l;
            }
        
        
        
return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna