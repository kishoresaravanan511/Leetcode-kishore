// Last updated: 12/10/2026, 10:03:11 PM
1class Solution {
2    public int firstMatchingIndex(String s) {
3        int n = s.length();
4        char[] ch = s.toCharArray();
5        for(int i=0;i<n;i++)
6        {
7            if(ch[i] == ch[n-i-1])
8            {
9                return i;
10            }
11        }
12        return -1;
13    }
14}