class Solution {
    static int Gcd(int a, int b)
    {
        if(b==0)
        {
            return a;
        }
        return Gcd(b,a%b);
    }
    public boolean isGoodArray(int[] nums) {
        if(nums.length ==1)
        {
            if(nums[0]==1)
            {
                return true;
            }
            else
            {
                return false;
            }
        }
        else
        {
            int gcd=nums[0];
            for(int i=1;i<nums.length;i++)
            {
                gcd=Gcd(gcd,nums[i]);
            }
            if(gcd==1)
            {
                return true;
            }
            else
            {
                return false;
            }
        }
    }
}