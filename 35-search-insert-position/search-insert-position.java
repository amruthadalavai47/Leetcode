public class Solution
{
    public static int searchInsert(int[] arr,int target)
    {
        int low = 0;
        int high = arr.length-1;
        while(low <= high)
        {
            int mid = low + (high - low)/2;
            if(arr[mid] == target)
            {
                return mid;
            }
            else if(arr[mid] > target)
            {
                high = mid -1;
            }
            else
            {
                low = mid +1;
            }
        }
        System.out.println("Target should be insert at index:"+ low);
        return low;
    }
}