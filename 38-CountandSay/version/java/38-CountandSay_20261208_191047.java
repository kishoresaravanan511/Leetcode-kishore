// Last updated: 12/8/2026, 7:10:47 PM
1class Solution {
2    public String countAndSay(int n) {
3        if (n == 1) return "1";
4        
5        String prev = countAndSay(n - 1);   //3
6        StringBuilder res = new StringBuilder();
7        
8        int i = 0;
9        while (i < prev.length()) {   //0<3
10            int count = 1;
11            while(i+1 < prev.length() && prev.charAt(i) == prev.charAt(i+1)) 
12            {
13                i++;
14                count++;
15            }
16            res.append(count).append(prev.charAt(i));
17            i++;
18        }
19        
20        return res.toString();
21    }
22}