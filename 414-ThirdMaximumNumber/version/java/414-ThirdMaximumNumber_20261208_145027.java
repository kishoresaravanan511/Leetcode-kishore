// Last updated: 12/8/2026, 2:50:27 PM
1class Solution {
2    public int thirdMax(int[] nums) {
3        int n = nums.length;
4        long first = Long.MIN_VALUE;
5        long second = Long.MIN_VALUE;
6        long third = Long.MIN_VALUE;
7
8        for(int x : nums)
9        {
10            if(x==first || x==second || x==third)   continue;
11            if(x>first)
12            {
13                third = second;
14                second = first;
15                first = x;
16            }
17            else if(x>second)
18            {
19                third = second;
20                second = x;
21            }
22            else if(x>third)
23            {
24                third = x;
25            }
26        }
27        return third == Long.MIN_VALUE ? (int)first : (int)third;
28    }
29}