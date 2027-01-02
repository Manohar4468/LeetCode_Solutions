class Solution {
    public int removeElement(int[] nums, int val) {
        int non_zero=0;
        int zero=0;
        while(zero<nums.length){
        while(zero < nums.length && nums[zero] != val)
        {
            zero++;
        }
        if(zero==nums.length)
        {
            break;
        }
        while(non_zero < nums.length && nums[non_zero] == val)
        {
            non_zero++;
        }
        if(non_zero==nums.length)
        {
            break;
        }
        if(zero < non_zero){
            int temp=nums[zero];
        nums[zero]=nums[non_zero];
        nums[non_zero]=temp;
        
        }
        else
        {
            non_zero++;
        }
        }
        int ans=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]!=val)
            {
                ans++;
            }
        }
        return ans;
    }
}