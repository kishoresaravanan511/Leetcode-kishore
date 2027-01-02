// Last updated: 1/2/2027, 12:36:39 PM
1class Solution {
2    public int secondHighest(String s) {
3        // int n = s.length();
4        int max = Integer.MIN_VALUE;
5        int secMax = Integer.MIN_VALUE;
6        for(char c : s.toCharArray())
7        {
8            if(Character.isDigit(c))
9            {
10                int n = c-'0';
11                if(n > max)
12                {
13                    secMax = max;
14                    max = n;
15                }
16                else if(n > secMax && n != max)
17                {
18                    secMax = n;
19                }
20            }
21        }
22        if(secMax != Integer.MIN_VALUE) return secMax;
23        return -1;
24    }
25}