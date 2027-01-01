class Solution {
    public int maxVowels(String s, int k) {

        int left = 0;
        int count = 0;
        int max = 0;
        for (int i = 0; i < k; i++) {
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                count++;
            }
        }
        max = count;
        for (int right = k; right < s.length(); right++) {
            char remove = s.charAt(left);
            if (remove == 'a' || remove == 'e' ||
                remove == 'i' || remove == 'o' ||
                remove == 'u') {
                count--;
            }
            left++;
            char add = s.charAt(right);
            if (add == 'a' || add == 'e' ||
                add == 'i' || add == 'o' ||
                add == 'u') {

                count++;
            }
            max = Math.max(max, count);
        }
        return max;
    }
}