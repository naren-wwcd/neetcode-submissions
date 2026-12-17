class Solution {
    public int trap(int[] h) {
        int i=0,j=h.length-1,lm=0,rm=0,w=0;
        while(i<=j)
        {
            if(h[i]<=h[j])
            {
                if(h[i]>lm)
                {
                    lm=h[i];
                }
                else
                {
                    w+=lm-h[i];
                }
                i++;
            }
            else
            {
                if(h[j]>rm)
                {
                    rm=h[j];
                }
                else
                {
                    w+=rm-h[j];
                }
                j--;

            }
        }
        return w;
    }
}
