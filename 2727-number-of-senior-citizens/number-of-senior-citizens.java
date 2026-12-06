class Solution {
    public int countSeniors(String[] details) {
        ArrayList<Integer> al=new ArrayList<>();
    for(String s:details)
    {
        String t=s.substring(11,13);
        al.add(Integer.parseInt(t));
    }
    int c=0;
    for(int i=0;i<al.size();i++)
    {
        if(al.get(i)>60)
        {
            c++;
        }
    }
    return c;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna