class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<int[]> ans= new ArrayList<>();
        int i=0;
        int j=0;
        
        while(i<firstList.length && j< secondList.length)
        {
            int x1=firstList[i][0];
            int y1=firstList[i][1];
            int x2=secondList[j][0];
            int y2=secondList[j][1];
            int temp1=Math.max(x1,x2);
            int temp2=Math.min(y1,y2);
            if(temp1 <= temp2)
            {
                ans.add(new int[]{temp1,temp2});
            }
            
                if(y1 < y2)
                {
                    i++;
                }
                else if(y1>y2)
                {
                    j++;
                }
                else
                {
                    i++;
                    j++;
                }
            
        }
        return ans.toArray(new int[ans.size()][]);
    }
    
}