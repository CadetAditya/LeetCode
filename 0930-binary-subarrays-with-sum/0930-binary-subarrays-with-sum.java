class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        HashMap<Integer,Integer> hm=new HashMap<>(); // hm<sum,count>

        hm.put(0,1);
        int sum=0;
        int count=0;

        for(int n: nums){
            sum+=n;

            int required=sum-goal;

            if(hm.containsKey(required)){
                count+=hm.get(required);
            }

            hm.put(sum,hm.getOrDefault(sum,0)+1);
        }

        return count;
    }
}