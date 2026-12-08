class Solution {
    static int Gcd(int a, int b)
    {
        if(b==0)
        {
            return a;
        }
       return  Gcd(b,a%b);
    }
    public int subarrayGCD(int[] nums, int k) {
        int cnt=0;
        for(int i=0;i<nums.length;i++)
        {
            int gcd=nums[i];
            for(int j=i;j<nums.length;j++)
            {
                gcd=Gcd(gcd,nums[j]);
                if(gcd==k)
                {
                    cnt++;
                }
            }
        }
        return cnt;
    }
}