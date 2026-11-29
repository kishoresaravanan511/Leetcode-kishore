// Last updated: 11/30/2026, 12:19:08 AM
1class Solution {
2    public List<Integer> findAnagrams(String s, String p) {
3        List<Integer> fin = new ArrayList<>();
4
5        if(p.length()>s.length())   return fin;
6
7        int n = s.length();
8        int[] freq = new int[26];
9        int[] windowFreq = new int[26];
10        int k=p.length();
11
12        for(char c : p.toCharArray())
13        {
14            freq[c-'a']++;
15        }
16
17        for(int i=0;i<k;i++)
18        {
19            windowFreq[s.charAt(i)-'a']++;
20        }
21        if(Arrays.equals(windowFreq,freq)) 
22            fin.add(0);   //initial window 
23
24        for(int i=k;i<n;i++)
25        {
26            windowFreq[s.charAt(i-k)-'a']--;  //shrink
27            windowFreq[s.charAt(i)-'a']++;  //expand
28
29            if(Arrays.equals(windowFreq,freq))
30            {
31                fin.add(i-k+1);   //finishing i with adding 1
32            }
33        }
34        return fin;
35    }
36}