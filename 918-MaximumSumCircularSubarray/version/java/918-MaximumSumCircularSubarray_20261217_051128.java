// Last updated: 12/17/2026, 5:11:28 AM
1class Solution {
2    public int maxSubarraySumCircular(int[] nums) {
3        int total = 0;
4
5        int maxSum = Integer.MIN_VALUE;
6        int minSum = Integer.MAX_VALUE;
7
8        int currMax = 0;
9        int currMin = 0;
10
11        for(int x:nums)
12        {
13            currMax = Math.max(x,currMax+x);
14            maxSum = Math.max(maxSum,currMax);
15            
16            currMin = Math.min(x,currMin+x);
17            minSum = Math.min(minSum,currMin);
18
19            total+=x;
20        }
21
22        if(maxSum < 0)
23            return maxSum;
24
25        return Math.max(total-minSum,maxSum);
26    }
27}