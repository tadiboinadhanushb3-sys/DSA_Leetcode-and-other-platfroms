class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        HashMap<Integer,Integer> hm1=new HashMap<>();
        for(int i=0;i<nums1.length;i++)
        {
            hm.put(nums1[i],hm.getOrDefault(nums1[i],0)+1);
        }
         for(int i=0;i<nums2.length;i++)
         {
           
           hm1.put(nums2[i],hm.getOrDefault(nums2[i],0)+1);
         }
         ArrayList<Integer> al=new ArrayList<>();
         ArrayList<Integer> al1=new ArrayList<>();
         for(int k:hm.keySet())
         {
            if(!hm1.containsKey(k))
            {
                al.add(k);
            }
         }
           for(int k:hm1.keySet())
         {
            if(!hm.containsKey(k))
            {
                al1.add(k);
            }
         }
               
        List<List<Integer>> r=new ArrayList<>();
        r.add(al);
        r.add(al1);
        return r;
    }
}