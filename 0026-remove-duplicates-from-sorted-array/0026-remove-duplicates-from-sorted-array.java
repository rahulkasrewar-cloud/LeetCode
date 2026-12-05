class Solution {
    public int removeDuplicates(int[] nums) {
        if( nums.length == 0){
            return 0;
        }
        int writepos = 0;

        for(int readpos = 1; readpos < nums.length; readpos++){
            if(nums[readpos] != nums[writepos]){
                writepos++;
                nums[writepos] = nums[readpos];
            }
        }
        return writepos + 1;
    }
}