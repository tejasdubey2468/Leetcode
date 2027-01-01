class Solution {
    public int minimumRecolors(String blocks, int k) {
        int left =0;
        int max = Integer.MIN_VALUE;
        int sum =0;
        for(int i =0;i<k;i++){
            if(blocks.charAt(i)=='B'){
            sum ++;
            }
        }
        max = sum;
        for(int r=k;r<blocks.length();r++){
            if(blocks.charAt(left)=='B'){
            sum --;
            } left++;
            if(blocks.charAt(r)=='B'){
            sum ++;
            }
               max=Math.max(max,sum);
           
        }return k-max;
        //required= total - max
    }
}