// Last updated: 11/30/2026, 10:24:10 PM
1class Solution {
2    public int lengthOfLastWord(String s) {
3        int i = s.length() - 1;
4        int lengthOfLastString=0;
5
6        while(i>=0 && s.charAt(i) == ' ')
7            i--;
8
9        while(i>=0 && s.charAt(i)!=' ')
10        {
11            i--;
12            lengthOfLastString++;
13        }
14        return lengthOfLastString;
15
16
17        //another solution...
18            // String[] cleaned = s.split(" ");
19            // int n = cleaned.length-1;
20            // return cleaned[n].length();
21    }
22}