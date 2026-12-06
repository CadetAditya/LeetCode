class Solution {
    public int pivotIndex(int[] nums) {
        int n=nums.length;
        int[] prefix =new int[n+1];

        prefix[0]=0;

        for(int i=1;i<n+1;i++){
            prefix[i]=prefix[i-1]+nums[i-1];
        }

        for(int i=0;i<n;i++){
            if(i==0){
                int lsum=prefix[n]-nums[i];

                if(lsum==0) return 0;
            }

            if(i==n-1){
                int rsum=prefix[n-1];

                if(rsum==0) return n-1;
            }

            int rSum=prefix[i];
            int lSum=prefix[n]-prefix[i+1];

            if(lSum == rSum) return i;
        }

        return -1;
    }
}