class Solution {
    public int findNumbers(int[] nums) {

        int count=0;
        for(int i=0;i<nums.length;i++)
        {
            int add=String.valueOf(nums[i]).length();
            if (add%2==0)
            {
                count++;
            }   
        }
        return count;
        
    }
}