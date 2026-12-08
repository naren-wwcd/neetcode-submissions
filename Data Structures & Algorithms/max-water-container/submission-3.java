class Solution {
    public int maxArea(int[] h) {
        int max=Integer.MIN_VALUE;
        int lm=0;
        int i=0,j=h.length-1;
        while(i<j)
        {
            lm=(j-i)*(Math.min(h[i],h[j]));
            max=max>lm?max:lm;
            if(h[i]<h[j])
            {
                i++;
            }
            else
            {
                j--;
            }
        }
        return max;
    }
}
