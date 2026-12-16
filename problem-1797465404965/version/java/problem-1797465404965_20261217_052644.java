// Last updated: 12/17/2026, 5:26:44 AM
1class Solution {
2    public boolean canConstruct(String ransomNote, String magazine) {
3
4        int[] freq = new int[128];
5
6        for(char c : magazine.toCharArray())
7        {
8            freq[c-'a']++;  //precompute
9        }
10        for(char ch : ransomNote.toCharArray())
11        {
12            if(--freq[ch-'a'] < 0)  //precompute
13            {
14                return false;
15            }
16        }
17        return true;
18    }
19}