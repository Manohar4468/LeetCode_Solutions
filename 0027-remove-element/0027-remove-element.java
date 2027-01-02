class Solution {
    public int removeElement(int[] nums, int val) {
        int val_position=0;
        int num_position=0;
        while(val_position<nums.length)
        {
            while(val_position < nums.length &&  nums[val_position]!=val)
            {
                val_position++;
            }
            if(val_position==nums.length)
            {
                break;
            }
            while(num_position< nums.length && nums[num_position]==val)
            {
                num_position++;
            }
            if(num_position==nums.length)
            {
                break;
            }
            if(val_position < num_position)
            {
            int temp=nums[val_position];
            nums[val_position]=nums[num_position];
            nums[num_position]=temp;
            }
            else
            {
            // val_position++;
            num_position++;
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