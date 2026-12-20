// Last updated: 12/20/2026, 8:35:54 AM
1class Solution {
2    public int calculateScore(String word, String chars, int[] limits) {
3        int n = limits.length;
4        Map<Character,Integer> m = new HashMap<>();
5        for(char c : word.toCharArray())
6            {
7                m.put(c,m.getOrDefault(c,0)+1); //a:2  b:2 c:1
8            }
9        int c = 0;
10        for(int i=0;i<n;i++)
11        {
12            if(m.containsKey(chars.charAt(i))){
13            if(m.get(chars.charAt(i)) == limits[i]  ||  m.get(chars.charAt(i)) > limits[i])
14            {
15                c+=limits[i];
16            }
17            else if(m.get(chars.charAt(i)) < limits[i])
18            {
19                c+=m.get(chars.charAt(i));
20            }
21            }
22        }
23        return c;
24    }
25}