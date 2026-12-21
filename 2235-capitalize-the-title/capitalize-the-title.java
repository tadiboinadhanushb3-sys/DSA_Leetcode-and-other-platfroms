class Solution {
    public String capitalizeTitle(String title) {
        String w[]=title.split(" ");
        String res="";
        for(String a:w)
        {
            if(a.length()>=3)
            {
            
            res+=Character.toUpperCase(a.charAt(0));
            res+=a.substring(1).toLowerCase();
            
            }
            else if(a.length()==1 || a.length()==2)
            {
                res+=a.toLowerCase();
            }
            else
            {
                res+=a;
            }
            res+=" ";

        }
        return res.trim();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna