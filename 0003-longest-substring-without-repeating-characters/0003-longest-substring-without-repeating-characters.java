class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> hs=new HashSet<>();

        if(s.isEmpty()) return 0;

        int window=1;
        int left=0;
        int right=0;

        while(right < s.length()){
            while(hs.contains(s.charAt(right))){
                hs.remove(s.charAt(left));
                left++;
            }
            hs.add(s.charAt(right));
            window=Math.max(window,right-left+1);
            right++;
        }

        return window;
    }
}