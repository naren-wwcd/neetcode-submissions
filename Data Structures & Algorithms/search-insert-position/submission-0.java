class Solution {
    public int searchInsert(int[] nums, int t) {
        int i=0,j=nums.length-1;
        while(i<=j)
        {
            int m=i+(j-i);
            if(nums[m]==t)
            {
                return m;
            }
            else if(nums[m]>t)
            {
                j=m-1;
            }
            else
            {
                i=m+1;
            }
        }
        return i;
    }
}