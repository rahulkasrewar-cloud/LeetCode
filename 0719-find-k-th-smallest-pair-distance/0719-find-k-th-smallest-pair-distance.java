class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        Arrays.sort(nums);

        int start = 0;
        int end = nums[nums.length - 1] - nums[0];

        while( start < end ){
            int mid = start + ( end - start ) / 2;
            int count = countpairswithdistanceAtmost(nums, mid);

            if(count >= k){
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        return start;
    }
    private int countpairswithdistanceAtmost(int[] nums, int maxdist){
        int count = 0;
        int left = 0;

        for(int right = 0; right < nums.length; right++){
            while(nums[right] - nums[left] > maxdist){
                left++;
            }
            count += right - left;
        }
        return count;
    }
}