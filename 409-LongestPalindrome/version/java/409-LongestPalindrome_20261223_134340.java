// Last updated: 12/23/2026, 1:43:40 PM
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
13            if(x%2==0)  //even freq
14            {
15                res+=x;
16            }
17            else  //odd freq
18            {
19                res+=x-1;
20                hasOddFreq = true;
21            }
22        }
23        if(hasOddFreq == true)  return res+1;
24        return res;
25    }
26}