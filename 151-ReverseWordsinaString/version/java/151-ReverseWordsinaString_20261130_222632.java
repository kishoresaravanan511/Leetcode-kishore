// Last updated: 11/30/2026, 10:26:32 PM
1class Solution {
2    public String reverseWords(String s) {
3        String[] words = s.trim().split("\\s+");  //s+ indicates one or more spaces (space = s, one or more = +)
4        StringBuilder str = new StringBuilder();
5
6        for(int i = words.length-1;i>=0;i--)
7        {
8            str.append(words[i]);
9            if(i != 0)  str.append(" ");
10        }
11        return str.toString();
12    }
13}