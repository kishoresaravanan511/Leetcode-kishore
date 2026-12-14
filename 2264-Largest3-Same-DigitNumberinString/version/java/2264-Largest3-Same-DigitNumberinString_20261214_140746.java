// Last updated: 12/14/2026, 2:07:46 PM
1class Solution {
2    public String largestGoodInteger(String num) {
3        char maxChar=' ';
4
5        for(int i=0;i<=num.length()-3;i++)
6        {
7            char c1 = num.charAt(i);
8            char c2 = num.charAt(i+1);
9            char c3 = num.charAt(i+2);   
10            if(c1==c2 && c2==c3)
11            {
12                if(c1>maxChar)
13                {
14                    maxChar = c1;
15                }
16            }
17        }
18        if(maxChar == ' ')
19        {
20            return "";
21        }
22        StringBuilder sb = new StringBuilder();
23        for(int i=0;i<3;i++)
24        {
25            sb.append(maxChar);
26        }
27        return sb.toString();
28    }
29}