// Last updated: 12/12/2026, 9:22:41 PM
1class Solution {
2    public int strStr(String haystack, String needle) {
3        if(haystack.contains(needle))
4            return haystack.indexOf(needle);
5        return -1;
6    }
7}