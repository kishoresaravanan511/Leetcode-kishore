// Last updated: 12/17/2026, 5:12:50 AM
1class Solution {
2    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
3        int[] arr = new int[nums.size()];
4        int minSum = Integer.MAX_VALUE;
5        for(int i=0;i<nums.size();i++)
6        {
7            arr[i] = nums.get(i);
8        }
9
10        
11        for(int i=0;i<arr.length;i++)
12        {
13            int sum = 0;
14            for(int j=i;j<arr.length;j++)
15            {
16                int n = j-i+1;
17                sum += arr[j];
18                if(sum > 0 && n >= l && n <= r)
19                {
20                    minSum = Math.min(minSum,sum);
21                }
22            }
23        }
24        if(minSum == Integer.MAX_VALUE) return -1;
25        return minSum;
26    }
27}