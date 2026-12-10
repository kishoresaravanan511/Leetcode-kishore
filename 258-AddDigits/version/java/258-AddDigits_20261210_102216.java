// Last updated: 12/10/2026, 10:22:16 AM
1class Solution {
2    public int addDigits(int num) {
3       int d;
4       int res=0;
5
6       while(num>=10)
7       {
8            res=0;
9
10        while(num!=0)
11       {
12            d=num%10;
13            res+=d;
14            num/=10;
15       } 
16            num=res;
17       }
18            return num;
19        
20    }
21}