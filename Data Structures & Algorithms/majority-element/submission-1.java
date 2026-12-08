class Solution {
    public int majorityElement(int[] nums) {
        int elm=nums[0];
        int f=1;
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]==elm)
            {
                f++;
            }
            else
            {
                f--;
            }
            if(f==0)
            {
                elm=nums[i];
                f=1;
            }
        }
        return elm;
    }
}