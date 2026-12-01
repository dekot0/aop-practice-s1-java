package homework.h03;

// https://leetcode.com/problems/hamming-distance/
public class T1 {
    class Solution {
        public int hammingDistance(int x, int y) {
            return Integer.bitCount(x ^ y);
        }
    }
}
