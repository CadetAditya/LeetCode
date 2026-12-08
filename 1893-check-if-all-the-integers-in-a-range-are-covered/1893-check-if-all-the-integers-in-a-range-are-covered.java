class Solution {
    public boolean isCovered(int[][] ranges, int left, int right) {
        int[] diff=new int[51];

        for(int arr[] : ranges){
            int st=arr[0];
            int end=arr[1];

            diff[st-1]+=1;
            diff[end]-=1;
        }

        int ans[]=new int[50];
        int sum=0;

        for(int i=0;i<50;i++){
            sum+=diff[i];
            ans[i]=sum;
        }

        for(int i=left-1; i<right;i++){
            if(ans[i] <= 0) return false;
        }

        return true;
    }
}