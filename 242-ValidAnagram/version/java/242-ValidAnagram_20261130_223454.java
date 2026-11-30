// Last updated: 11/30/2026, 10:34:54 PM
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        int[] freqS = new int[26];
4        
5        for(char c : s.toCharArray())
6        {
7            freqS[c - 'a']++;
8        }
9        for(char ch : t.toCharArray())
10        {
11            freqS[ch - 'a']--;
12        }
13
14        for(int x : freqS)
15        {
16            if(x!=0)    return false;
17        }
18        return true;
19    }
20}