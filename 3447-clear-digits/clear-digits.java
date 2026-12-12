class Solution {
    public String clearDigits(String s) {
        StringBuilder res=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(Character.isDigit(ch))
            {
                if(res.length()>0)
                {
                    if(res.length()>0)
                    {
                        res.deleteCharAt(res.length()-1);
                    }

                }
            }
                else
                {
                    res.append(ch);
                }
            }
        
        return res.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna