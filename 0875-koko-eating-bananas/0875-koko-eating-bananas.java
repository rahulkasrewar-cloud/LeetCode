class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int start = 1;
        int end = 0;
        
        for (int pile : piles) {
            if (pile > end) {
                end = pile;
            }
        }
        while (start < end) {
            int mid = start + (end - start) / 2;

            if (canFinish(piles, h, mid)) {
                end = mid; // mid works, look for a smaller valid speed
            } else {
                start = mid + 1; // mid is too slow, need a faster speed
            }
        }
        return start;
    }
    private boolean canFinish(int[] piles, int h, int speed) {
        long totalHours = 0;
        for (int pile : piles) {
            totalHours += ((long) pile + speed - 1) / speed;
            if (totalHours > h) {
                return false;
            }
        }
        return totalHours <= h;
    }
}