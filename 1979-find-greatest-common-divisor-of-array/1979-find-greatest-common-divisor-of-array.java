class Solution {
    static int gcd(int a, int b)
    {
        if(b==0)
        {
            return a;
        }
        return gcd(b,a%b);
    }
    public int findGCD(int[] nums) {
        int mini=Integer.MAX_VALUE;
        int maxi=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]<mini)
            {
                mini=nums[i];
            }
            if(nums[i]>maxi)
            {
                maxi=nums[i];
            }
        }
        return gcd(maxi,mini);
    }
}