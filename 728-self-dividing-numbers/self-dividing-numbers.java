class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=left;i<=right;i++)
        {
            int c=0;
            int c1=0;
            int t=i;
            int k=i;
            int m=i;
            while(k!=0)
            {
                c++;
                k=k/10;
            }
            while(t!=0)
            {
                int d=t%10;
                if(d==0)
                {
                    c1=-1;
                    break;
                }
                if(m%d==0)
                {
                 c1++;
                }
                t=t/10;

                
            }
            if(c==c1)
            {
                al.add(i);
            }
        }
        return al;
    }
}