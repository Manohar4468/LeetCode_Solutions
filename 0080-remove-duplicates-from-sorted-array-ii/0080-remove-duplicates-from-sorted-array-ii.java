class Solution {
    public int removeDuplicates(int[] nums) {
        int m_pointer=0;
        int i_pointer=0;
        int cnt=1;
        if(nums.length==0)
        {
            return 0;
        }
        while(m_pointer<nums.length)
        {
            if(m_pointer+1 < nums.length &&nums[m_pointer]==nums[m_pointer+1])
            {
                cnt+=1;
                m_pointer+=1;
            }
            else
            {
                for(int i=0;i<Math.min(cnt, 2);i++)
                {
                    nums[i_pointer++]=nums[m_pointer];
                }
                cnt=1;
                m_pointer+=1;
                if(m_pointer==nums.length)
                {
                    break;
                }
            }
        }
        return i_pointer;
    }
}