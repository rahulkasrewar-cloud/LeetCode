class Solution {
    public int longestConsecutive(int[] nums) {
        if( nums == null || nums.length == 0){
            return 0;
        }
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        int longest = 0;
        for(int num : set){
            if(!set.contains(num - 1)){
                int nextexpected = num;
                int chainlength = 1;

                while(set.contains(nextexpected + 1)){
                    nextexpected++;
                    chainlength++;
                }
                longest = Math.max(longest, chainlength);
            }
        }
        return longest;
    }
}