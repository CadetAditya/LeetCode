class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int diff[]=new int[s.length()+1];
        Arrays.fill(diff,0);

        for(int arr[] : shifts){
            int st=arr[0];
            int end=arr[1];
            int dir=arr[2];

            if(dir == 1){
                diff[st]+=1;
                diff[end+1]-=1;
            }
            else{
                diff[st]-=1;
                diff[end+1]+=1;
            }
        }

        char[] sArr=s.toCharArray();
        int sum=0;
        for(int i=0;i<s.length();i++){
            sum+=diff[i];
            int shift=((sum%26)+26)%26;
            sArr[i]=(char)('a' + (sArr[i]-'a'+shift) %26);
        }


        return new String(sArr);


    }
}