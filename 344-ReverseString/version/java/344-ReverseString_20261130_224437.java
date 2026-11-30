// Last updated: 11/30/2026, 10:44:37 PM
1class Solution {
2    public void reverseString(char[] s) {
3       int st=0,en=s.length-1;
4       int i;
5       while(st<en)
6       {
7        char temp = s[st];
8        s[st] = s[en];
9        s[en] = temp;
10        st++;
11        en--;
12       }
13       for(i=0;i<s.length-1;i++)
14            System.out.print(s[i]);
15    }
16}