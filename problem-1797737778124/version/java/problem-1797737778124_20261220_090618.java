// Last updated: 12/20/2026, 9:06:18 AM
1class Solution {
2    public long extremumRatioSum(int[] nums) {
3        int n = nums.length;
4    //     int min = Integer.MAX_VALUE;
5    //     int max = Integer.MIN_VALUE;
6    //     int sum = 0;
7    //     for(int i=0;i<n;i++)
8    //     {
9    //         min = Integer.MAX_VALUE;
10    //         max = Integer.MIN_VALUE;
11    //     for(int j=i;j<n;j++)
12    //     {
13    //         min = Math.min(min,nums[j]);
14    //         max = Math.max(max,nums[j]);
15
16    //         sum += helper(min,max);
17    //     }
18    //     }
19    //     return (long)sum;
20    // }
21    // private int helper(int m, int n)
22    // {
23    //     return m/n;
24    // }
25
26        long c = 0;
27        long sum = 0;
28        for(int i=0;i<n;i++)
29        {
30            if(i > 0 && nums[i] == nums[i-1])
31            {
32                c++;
33            }
34            else
35            {
36                c=1;
37            }
38            sum+=c;
39        }
40        return sum;
41    }
42}