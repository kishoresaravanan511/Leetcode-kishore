// Last updated: 11/30/2026, 11:06:18 PM
1class Solution {
2    public int longestPalindrome(String s) {
3        Map<Character,Integer> m = new HashMap<>();
4
5        for(char c : s.toCharArray())
6        {
7            m.put(c,m.getOrDefault(c,0)+1);
8        }
9        int res = 0;
10        boolean hasOddFreq = false;
11        for(int x : m.values())
12        {
13            if(x%2==0)
14            {
15                res+=x;
16            }
17            else
18            {
19                res+=x-1;
20                hasOddFreq = true;
21            }
22        }
23        if(hasOddFreq)  return res+1;
24        return res;
25    }
26}