// Last updated: 12/29/2026, 10:59:34 PM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        
4        int max = Integer.MIN_VALUE;
5        int sum=0;
6        //kadane's algorithmm  O(n)
7        for(int i=0;i<nums.length;i++)
8        {
9            sum+=nums[i];
10            max = Math.max(sum,max);
11
12            if(sum<0)
13            {
14                sum=0;
15            } 
16        }
17        return max;
18    }
19}