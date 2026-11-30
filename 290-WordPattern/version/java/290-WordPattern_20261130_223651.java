// Last updated: 11/30/2026, 10:36:51 PM
1import java.util.HashMap;
2
3class Solution {
4    public boolean wordPattern(String pattern, String s) {
5
6        String[] words = s.split(" ");
7
8        // Length check
9        if (pattern.length() != words.length) {
10            return false;
11        }
12
13        HashMap<Character, String> map1 = new HashMap<>(); // pattern → word
14        HashMap<String, Character> map2 = new HashMap<>(); // word → pattern
15
16        for (int i = 0; i < pattern.length(); i++) {
17
18            char p = pattern.charAt(i);
19            String w = words[i];
20
21            if (map1.containsKey(p)) {
22                if (!map1.get(p).equals(w)) {
23                    return false;
24                }
25            } else {
26                map1.put(p, w);
27            }
28
29            if (map2.containsKey(w)) {
30                if (map2.get(w) != p) {
31                    return false;
32                }
33            } else {
34                map2.put(w, p);
35            }
36        }
37
38        return true;
39    }
40}
41