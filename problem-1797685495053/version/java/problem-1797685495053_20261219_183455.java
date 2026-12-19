// Last updated: 12/19/2026, 6:34:55 PM
class Solution {
    public String replaceDigits(String s) {

        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {

            int x = arr[i] - '0';

            arr[i] = (char)(arr[i - 1] + x);
        }

        return new String(arr);
    }
}