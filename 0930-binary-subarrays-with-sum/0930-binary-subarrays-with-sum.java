class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int ans=0;
        int l=0;
        int sum=0;
        for(int r=0;r<nums.length;r++){
             sum+=nums[r];
             while(sum>goal&&l<r){
                  sum-=nums[l];
                  l++;
             }
             if(sum==goal){
                ans++;
                int k=l;
                while(nums[k]==0&&k<r){
                 ans++;
                k++;         
             }
             }
        }
        return ans;
    }
}