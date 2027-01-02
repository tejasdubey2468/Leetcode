class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq= new int[26];
        int left=0;
        int maxfreq=0;
        int maxlen=0;
        for(int right =0;right<s.length();right ++){
            char ch = s.charAt(right);
            freq[ch-'A']++;
            maxfreq=Math.max(maxfreq,freq[ch-'A']);
            int length = right -left+1;
            if(length-maxfreq>k){
                freq[s.charAt(left)-'A']--;
                left++;
            }
            length=right -left+1;
            maxlen=Math.max(length,maxlen);
        }
        return maxlen;
    }
}