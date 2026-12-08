// Last updated: 12/8/2026, 12:18:57 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int max = 0;
4        int c = 0;
5        for(int x:nums)
6        {
7            if(x==1)
8            {
9                c++;
10            }
11            else
12            {
13                max = Math.max(max,c);
14                c=0;
15            }
16        }
17        return max>c ? max : c;
18    }
19}