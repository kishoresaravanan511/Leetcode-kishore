// Last updated: 1/2/2027, 12:37:04 PM
class Solution {
    public int secondHighest(String s) {
        String num = s.replaceAll("[^0-9]", "");

        List<Integer> lt = new ArrayList<>();

        for (int i = 0; i < num.length(); i++) {
            lt.add(num.charAt(i) - '0');
        }

        int count = 0;

        for (int i = 9; i >= 0; i--) {
            if (lt.contains(i)) {
                count++;

                if (count == 2) {
                    return i;
                }
            }
        }

        return -1;
    }
}