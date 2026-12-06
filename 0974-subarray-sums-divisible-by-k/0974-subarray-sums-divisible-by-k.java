class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>(); //hm<remainder,count>

        hm.put(0,1);
        int sum=0;
        int count=0;

        for(int n: nums){
            sum+=n;

            int r=sum%k;

            if(r<0) r+=k;

            if(hm.containsKey(r)){
                count+=hm.get(r);
            }

            hm.put(r,hm.getOrDefault(r,0)+1);
        }

        return count;
    }
}