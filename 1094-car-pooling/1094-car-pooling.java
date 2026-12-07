class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int diff[] =new int[1001];

        for(int []arr : trips ){
            int pass=arr[0];
            int from=arr[1];
            int to=arr[2];

            diff[from]+=pass;
            diff[to]-=pass;
        }

        int sum=0;

        for(int i: diff){
            sum+=i;

            if(sum>capacity) return false;
        }

        return true;
    }
}