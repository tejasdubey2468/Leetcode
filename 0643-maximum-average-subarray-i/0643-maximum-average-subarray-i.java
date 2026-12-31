class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum =0;
        int left =0;
        for(int i =0;i<k;i++){
            sum = sum +nums[i];
        }
        double maxSum= sum;
        for(int right =k;right <nums.length;right ++){
            sum = sum+nums[right];
            sum = sum -nums[left];
            left++;
            maxSum = Math.max(maxSum, sum);
        }return maxSum/k;

    }
}