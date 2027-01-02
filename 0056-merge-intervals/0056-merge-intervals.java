class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        if(intervals.length==1)
        {
            return intervals;
        }
        List<int[]> ans= new ArrayList<>();
        int start=intervals[0][0];
        int end=intervals[0][1];
        int j=1;
        while(j<intervals.length)
        {
            if(intervals[j][0]<=end)
            {
                end=Math.max(end,intervals[j][1]);
                j++;
            }
            else
            {
                ans.add(new int[]{start,end});
                start=intervals[j][0];
                end=intervals[j][1];
                j++;
            }
        }
        ans.add(new int[]{start,end});
        return ans.toArray(new int[ans.size()][]);
    }
}