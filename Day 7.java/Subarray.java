/*class Subarray {
    public static void main(String[] args)
    {
        int arr[]={2,4,6,8};
        for (int i=0; i<arr.length;i++)
        {
            for(int j=i;j<arr.length;j++)
            {
                for(int k=i;k<=j;k++)
                {
                    System.out.print(arr[k]+" ");
                }
            }
            System.out.println();
        }
        
    }
    
    
}*/

class Subarray{
    static void maxSubArray(int[] nums)
        {
            int maxSum = nums[0];
            int currSum = nums[0];

            int start = -1;
            int end = -1;
            int tempStart = -1;
            
            for(int i=1; i<nums.length; i++)
            {
                currSum = Math.max(nums[i],currSum+nums[i]);

                maxSum = Math.max(currSum, maxSum);
            }
            return maxSum;
}
