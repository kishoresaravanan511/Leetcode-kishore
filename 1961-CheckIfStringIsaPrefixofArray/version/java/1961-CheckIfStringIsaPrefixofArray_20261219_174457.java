// Last updated: 12/19/2026, 5:44:57 PM
1class Solution {
2    public boolean isPrefixString(String s, String[] words) {
3        int n = words.length;
4        StringBuilder sb = new StringBuilder();
5
6        for(String str : words)
7        {
8            sb.append(str);
9            if(s.equals(new String(sb)))
10                return true;
11        }
12
13        return false;
14    }
15}