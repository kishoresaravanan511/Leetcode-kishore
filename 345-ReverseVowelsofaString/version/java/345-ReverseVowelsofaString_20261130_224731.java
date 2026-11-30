// Last updated: 11/30/2026, 10:47:31 PM
1class Solution {
2    public String reverseVowels(String s) {
3        char[] arr = s.toCharArray();
4        int i = 0;
5        int j = arr.length-1;
6        String vowels = "aeiouAEIOU";
7
8        while(i<j)
9        {
10            //for finding first starting vowel
11            while(i<j && vowels.indexOf(arr[i]) == -1)
12            {
13                i++;
14            }
15
16            //for finding last vowel
17            while(i<j && vowels.indexOf(arr[j]) == -1)
18            {
19                j--;
20            }
21
22            char temp = arr[j];
23            arr[j] = arr[i];
24            arr[i] = temp;
25
26            i++;
27            j--;
28        }
29        return new String(arr);
30    }
31}