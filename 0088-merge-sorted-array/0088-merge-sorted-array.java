class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int len= m+n;
        int gap=(int)Math.ceil((double)len/2);
        for(int i=0;i<n;i++)
        {
            nums1[m+i]=nums2[i];
        }
        while(gap>=1)
        {
            int i=0;
            int j=gap+i;
            while(j<len)
            {
                if(nums1[j]<nums1[i])
                {
                    int temp=nums1[i];
                    nums1[i]=nums1[j];
                    nums1[j]=temp;
                }
                i++;
                j++;
            }
            if(gap==1)
            {
                break;
            }
            gap=(int)Math.ceil((double)gap/2);
        }
    }
}