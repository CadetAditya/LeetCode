class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>(); // hm<sum,count>

        hm.put(0,1);
        int sum=0;
        int count=0;

        for(int n: nums){
            sum+=n;
            int fi=sum-k;

            if(hm.containsKey(fi)){
                count+=hm.get(fi);
            }

            hm.put(sum,hm.getOrDefault(sum,0)+1);
        }
        return count;

    }
}