class Solution {
    public int shipWithinDays(int[] w, int days) {
        int s=max(w);
        int e=total(w);
        while(s<=e)
        {
            int m=s+(e-s)/2;
            if(find(w,m)>days)
            {
                s=m+1;
            }
            else
            {
                e=m-1;
            }
        }
        return s;
    }
    public int find(int[] arr,int a)
    {
        int w=0,d=1;
        for(int i:arr)
        {
            if(w+i<=a)
            {
                w+=i;
            }
            else
            {
                w=i;
                d++;
            }
        }
        return d;
    }
    public int max(int[] arr)
    {
        int max=Integer.MIN_VALUE;
        for(int i:arr)
        {
            max=Math.max(max,i);
        }
        return max;
    }
    public int total(int[] arr)
    {
        int total=0;
        for(int i:arr)
        {
            total+=i;
        }
        return total;
    }
}