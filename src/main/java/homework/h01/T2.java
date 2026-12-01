package homework.h01;

// https://leetcode.com/problems/a-number-after-a-double-reversal/
public class T2 {
        public int addDigits(int num) {

            if (num == 0) {
                return 0;
            }
            return 1 + (num - 1) % 9;
        }

    public boolean isSameAfterReversals(int i) {
        return false;
    }
}


