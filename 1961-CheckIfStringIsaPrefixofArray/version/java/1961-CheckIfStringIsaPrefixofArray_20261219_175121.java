// Last updated: 12/19/2026, 5:51:21 PM
1class Solution {
2    public boolean isPrefixString(String s, String[] words) {
3        // int n = words.length;
4        // StringBuilder sb = new StringBuilder();
5
6        // for(String str : words)
7        // {
8        //     sb.append(str);
9        //     if(s.equals(new String(sb)))
10        //         return true;
11        // }
12
13        // return false;
14
15        int ind = 0;
16
17        for(String str : words)
18        {
19            if(!s.startsWith(str,ind))
20            {
21                return false;
22            }
23            ind += str.length();
24            if(ind == s.length())
25            {
26                return true;
27            }
28        }
29        return false;
30    }
31}