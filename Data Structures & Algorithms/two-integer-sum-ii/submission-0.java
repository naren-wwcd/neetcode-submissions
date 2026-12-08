class Solution {
    public int[] twoSum(int[] n, int t) {
        int i=0,j=n.length-1;
        while(i<j)
        {
            if(n[i]+n[j]==t)
            {
                return new int[]{i+1,j+1};
            }
            else if(n[i]+n[j]<t)
            {
                i++;
            }
            else
            {
                j--;
            }
        }
        return new int[]{-1,-1};
    }
}
