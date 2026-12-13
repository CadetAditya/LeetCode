class Solution {
    public String replaceDigits(String s) {
        char[] arr=s.toCharArray();

        for(int i=0;i<=arr.length-2;i+=2){
            char ch=arr[i];
            int n= arr[i+1] - '0';

            arr[i+1]=(char) (ch+n);

        }

        return new String(arr);
    }
}