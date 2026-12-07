class Solution {
    public boolean canAliceWin(int[] nums) {
       int asum=0;
       int bsum=0;
       for(int i=0;i<nums.length;i++){
            if(nums[i]>9){
                bsum+=nums[i];
            }else{
                asum+=nums[i];
            }
       }
       if(bsum==asum){
        return false;
       }
       return true;
    }
}