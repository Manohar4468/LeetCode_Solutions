class Solution {
    public int removeDuplicates(int[] nums) {
        int pointer=0;
        int i=1;
        while(i<nums.length)
        {
            if(nums[i]>nums[pointer] && nums[i]!=nums[i-1])
            {
                int temp=nums[pointer+1];
                nums[pointer+1]=nums[i];
                nums[i]=temp;
                pointer++;
            }
            i++;
        }
        return pointer+1;
    }
}