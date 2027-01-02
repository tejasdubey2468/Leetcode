
class Solution {
    public int minOperations(int[] nums) {

        Arrays.sort(nums);

        int n = nums.length;
        int maxCount = 0;
        int left = 0;

        // Remove duplicates
        int k = 0;

        for (int i = 0; i < n; i++) {

            if (k == 0 || nums[i] != nums[k - 1]) {
                nums[k] = nums[i];
                k++;
            }
        }

        // Sliding window
        left = 0;

        for (int right = 0; right < k; right++) {

            while ((long) nums[right] - nums[left] >= n) {
                left++;
            }

            int count = right - left + 1;

            maxCount = Math.max(maxCount, count);
        }

        return n - maxCount;
    }
}
