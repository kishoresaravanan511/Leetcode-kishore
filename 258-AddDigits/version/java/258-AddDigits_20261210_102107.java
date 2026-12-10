// Last updated: 12/10/2026, 10:21:07 AM
class Solution {
    public int addDigits(int num) {
        // Using the digital root formula to solve the problem in O(1) time
        if (num == 0) return 0;
        if (num % 9 == 0) return 9;
        return num % 9;
    }
}