class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> hs=new HashSet<>();
        char s1[]=s.toCharArray();
        for(char ch:s1)
        {
            if( Character.isDigit(ch))
            {
                int k1=Character.getNumericValue(ch);
                hs.add(k1);
            }
        }
        ArrayList<Integer> al=new ArrayList<>(hs);
        if(al.size()<=1)
        {
            return -1;
        }
        int k=al.get(al.size()-2);
        return k;
    }
}