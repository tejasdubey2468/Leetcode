class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum =0;
        int count =0;
        for(int i =0;i<k;i++){
            sum = sum +arr[i];
        }
        if (sum >= k * threshold) {
            count++;
        }
        int maxSum =sum;
        for(int right =k;right <arr.length;right ++){
            sum =sum +arr[right];
            sum = sum -arr[right-k];
            // maxSum=Math.max(maxSum, sum);
            int avg = sum/k;
           if(avg>=threshold){
            count++;
           }
        }return count ;
    }
}