// Last updated: 12/16/2026, 10:35:23 PM
1class Solution {
2    public String reverseOnlyLetters(String s) {
3        char[] arr = s.toCharArray();
4
5        int i = 0;
6        int j = arr.length-1;
7
8        while(i<=j)
9        {
10            if(!Character.isLetter(arr[i]))
11            {
12                i++;
13            }
14            else if(!Character.isLetter(arr[j]))
15            {
16                j--;
17            }
18            else
19            {
20                char temp = arr[j];
21                arr[j] = arr[i];
22                arr[i] = temp;
23                i++;
24                j--;
25            }
26        }
27        return new String(arr);
28    }
29}