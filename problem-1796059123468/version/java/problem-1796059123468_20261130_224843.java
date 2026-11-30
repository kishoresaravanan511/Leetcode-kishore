// Last updated: 11/30/2026, 10:48:43 PM
1class Solution {
2    public char findTheDifference(String s, String t) {
3        int[] freq = new int[26];
4
5        for(int x:s.toCharArray())
6        {
7            freq[x - 'a']++;
8        }
9        for(int i=0;i<t.length();i++)
10        {
11            char ch = t.charAt(i);
12            freq[ch-'a']--;
13        
14            if(freq[ch - 'a'] < 0)   //negative freq is one time occured one
15                return ch;
16        }
17
18        return ' ';
19    }
20}