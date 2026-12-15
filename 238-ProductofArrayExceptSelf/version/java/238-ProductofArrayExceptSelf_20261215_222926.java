// Last updated: 12/15/2026, 10:29:26 PM
1class Solution {
2    public int[] productExceptSelf(int[] nums) {
3        int n = nums.length;
4        int[] ans = new int[n];
5        ans[0] = 1;
6        //prefix
7        for(int i=1;i<n;i++)
8        {
9            ans[i] = ans[i-1]*nums[i-1];
10        }
11        System.out.print(Arrays.toString(ans));
12        //suffix
13        int rightSide = 1;
14        for(int i=n-1;i>=0;i--)
15        {
16            //important
17            ans[i] = ans[i]*rightSide;
18            rightSide = rightSide*nums[i]; 
19        }
20        return ans;
21
22        // int n = nums.length;
23        // int[] ans = new int[n];
24        // ans[0] = 1;
25        // for(int i=1;i<n;i++)
26        // {
27        //     ans[i] = ans[i-1]*nums[i-1];
28        // }
29        // int suffix = 1;
30        // for(int i = n-1;i>=0;i--)
31        // {
32        //     ans[i] = suffix*ans[i];
33        //     suffix = nums[i]*suffix;
34        // }
35        // return ans;
36    }
37}