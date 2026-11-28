class Solution {
    public int findComplement(int num) {
         long mask = 0;
        int temp = num;

        while( temp > 0 ){
            mask = ( mask<< 1) | 1;
            temp >>= 1;
        }
        return num ^ (int) mask;
    }
}