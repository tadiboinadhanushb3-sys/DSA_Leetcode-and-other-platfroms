class Solution {
    public String firstPalindrome(String[] words) {

        for(String w:words)
        {
                String res="";
            int k=w.length();
            res = new StringBuilder(w).reverse().toString();
           if(res.equals(w))
           {
            return res;
           }
        }
        return "";
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna