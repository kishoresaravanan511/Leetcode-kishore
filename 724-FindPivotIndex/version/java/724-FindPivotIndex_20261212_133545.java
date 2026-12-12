// Last updated: 12/12/2026, 1:35:45 PM
1class Solution {
2    public int pivotIndex(int[] nums) {
3//         int totalSum=0;
4//         for(int x:nums)
5//             totalSum+=x;
6        
7//         int leftSum = 0;
8//         for(int i=0;i<nums.length;i++)
9//         {
10//             int rightSum = totalSum-leftSum-nums[i];
11
12//             if(leftSum==rightSum)
13//                 return i;
14
15//             leftSum+=nums[i];
16//         }
17//         return -1;
18//     }
19// }
20
21            int n = nums.length;
22            int[] pref = new int[n];
23            pref[0] = nums[0];
24            for(int i=1;i<n;i++)
25                {
26                    pref[i] = pref[i-1] + nums[i];
27                }
28
29            int[] suff = new int[n];
30            suff[suff.length-1] = nums[suff.length-1]; 
31            for(int i=n-2;i>=0;i--)
32                {
33                    suff[i] = suff[i+1] + nums[i];
34                }
35                System.out.print(Arrays.toString(suff));
36            for(int i=0;i<n;i++)
37                {
38                    int l = pref[i];
39                    int r = suff[i];
40
41                    if(l == r)
42                    {
43                        System.out.println(i);
44                        return i;
45                    }
46                }
47           return -1;
48    }
49}
50
51
52
53
54
55
56
57
58
59
60
61
62
63// class Solution {
64//    public int pivotIndex(int[] nums) {
65//         int n = nums.length;
66//         int total = 0;
67//         for(int x : nums)
68//         {
69//             total+=x;
70//         }
71//         int lSum=0;
72//         int rSum = 0;
73//         for(int i=0;i<n;i++)
74//         {
75//             rSum = total-lSum-nums[i];
76//             if(lSum == rSum)
77//             {
78//                 return i;
79//             }
80//             lSum+=nums[i];
81//         }
82//         return -1;
83//     }
84// }
85
86
87
88
89
90
91
92
93