// Last updated: 12/9/2026, 7:18:33 PM
1class Solution {
2    public double myPow(double x, int n) {
3        double ans = Math.pow(x,n);
4        return ans;
5
6        // if(n<=0)
7        // {
8        //     return 1;
9        // }
10        // else
11        // {
12        //     return x * myPow(x,n-1);
13        // }
14    }
15}