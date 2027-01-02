class Solution {
    public int sumOfUnique(int[] nums) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        int sum=0;
        for(int i:nums)
        {
            hm.put(i,hm.getOrDefault(i,0)+1);
        }
        for(int k:hm.keySet())
        {
            if(hm.get(k)==1)
            {
                sum+=k;
            }
        }
        return sum;
    }
}