class Solution {
    public void moveZeroes(int[] nums) {
        int non_zero=0;
        int zero=0;
        while(zero<nums.length){
        while(zero < nums.length && nums[zero] != 0)
        {
            zero++;
        }
        if(zero==nums.length)
        {
            break;
        }
        while(non_zero < nums.length && nums[non_zero] == 0)
        {
            non_zero++;
        }
        if(non_zero==nums.length)
        {
            break;
        }
        if(zero < non_zero){
        nums[zero]=nums[non_zero];
        nums[non_zero]=0;
        zero++;
        non_zero++;
        }
        else
        {
            non_zero++;
        }
        }
        
    }
}