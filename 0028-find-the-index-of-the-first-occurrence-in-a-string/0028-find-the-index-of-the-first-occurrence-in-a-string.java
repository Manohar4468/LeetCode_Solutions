class Solution {
    public int strStr(String haystack, String needle) {
        int start=0;
        if (needle.length() == 0) {
            return -1;
        }
        if(haystack.equals(needle))
        {
            return 0;
        }
        while(start< haystack.length())
        {
            if(haystack.charAt(start)==needle.charAt(0))
            {
                if(start+needle.length() <= haystack.length() && needle.equals(haystack.substring(start, start+needle.length())))
                {
                    return start;
                }
            }
            start++;
        }
        return -1;
    }
}