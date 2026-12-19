// Last updated: 12/19/2026, 6:33:12 PM
1class Solution {
2    public String replaceDigits(String s) {
3        int n = s.length();
4        StringBuilder sb = new StringBuilder();
5        for(int i=0;i<n;i++)
6        {
7            if(Character.isAlphabetic(s.charAt(i)))
8            {
9                sb.append(s.charAt(i));
10            }
11            else
12            {
13                int x = s.charAt(i)-'0';
14                // char res = shift(s.charAt(i-1),x);
15                //for(int j=0;j<x;j++)
16                   shift(s.charAt(i-1),x,sb);
17            }
18        }
19        return new String(sb);
20    }
21    private void shift(char c , int n,StringBuilder sb)
22    {
23        sb.append(c+=n);
24        // return sb;
25    }
26}