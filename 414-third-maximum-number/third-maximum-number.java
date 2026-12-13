class Solution 
{
    public int thirdMax(int[] nums) 
    {
        long firstMax = Long.MIN_VALUE;
        long secondMax = Long.MIN_VALUE;
        long thirdmax = Long.MIN_VALUE;

        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] > firstMax)
            {
                thirdmax = secondMax;
                secondMax = firstMax;
                firstMax = nums[i];
            }
            else if(nums[i] < firstMax && nums[i] > secondMax)
            {
                thirdmax = secondMax;
                secondMax = nums[i];
            }
            else if(nums[i] < secondMax && nums[i] > thirdmax)
            {
                thirdmax = nums[i];
            }
        }

        if(thirdmax == Long.MIN_VALUE)
        {
            return (int)firstMax;
        }

        return (int)thirdmax;
    }
}