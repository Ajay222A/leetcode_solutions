class Solution {
    public int removeElement(int[] nums, int val) {
        //27,349,1
        int i=0;
        int j=nums.length-1;
        while(i<=j){
            if(nums[j]==val) j--;
            else if(nums[i]==val){
                nums[i]=nums[j];
                i++;
                j--;
            }
            else i++;
        }
        return i;
        
    }
}