class Solution {
    public int removeDuplicates(int[] nums) {
        int k=2;
        for(int i=2;i<nums.length;i++){
            if(nums[i]!=nums[k-2]){
                nums[k]=nums[i];
                k++;
            }

            if(nums.length<=2){
                return nums.length;
            }
        }return k;
    }
}