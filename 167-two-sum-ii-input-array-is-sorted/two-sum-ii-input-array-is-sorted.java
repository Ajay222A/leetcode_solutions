class Solution {
    public int[] twoSum(int[] numbers, int target) {

        int i=0;
        int j=numbers.length-1; 
        while((numbers[i]+numbers[j])!=target)
        {

            if((numbers[j]+numbers[i])<target)i++;
            else j--;
        }
        int[] index={i+1,j+1};
        return  index;
        
    }
}