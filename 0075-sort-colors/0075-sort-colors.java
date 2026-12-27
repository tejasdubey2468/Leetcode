class Solution {
    public void sortColors(int[] nums) {
    
     int left=0;
    int right=nums.length-1;
    int a=0;
    while(a<=right){
        if(nums[a]==0){
            int temp=nums[left];
            nums[left]=0;
            nums[a]=temp;
            left++;
            a++;
        }
        else if(nums[a]==2){
            int temp=nums[right];
            nums[right]=2;
            nums[a]=temp;
            right--;    
        }
        else{
            a++;
        }
    }
    } 
}