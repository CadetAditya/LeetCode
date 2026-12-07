class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int diff[]=new int[n+1];

        for(int[] arr: bookings){
            int fStart=arr[0];
            int fLast=arr[1];
            int seats=arr[2];

            diff[fStart-1]+=seats;
            diff[fLast]-=seats;
        }

        int ans[]=new int[n];

        int sum=0;
        
        for(int i=0;i<n;i++){
            sum+=diff[i];
            ans[i]=sum;
        }

        return ans;
    }
}