// Last updated: 11/30/2026, 2:47:56 PM
1// class Solution {
2//     public int maxArea(int[] height) {
3//         int left = 0;
4//         int right = height.length-1;
5//         int maxx = Integer.MIN_VALUE;
6
7//         while(left<right)
8//         {
9//         int width = right - left;   //8   //7
10
11//         int hght = Math.min(height[left],height[right]);   //1   //7
12        
13//         maxx=Math.max(maxx,width*hght);   //8   //49
14
15//             if(height[left]<=height[right])   //1
16//                 left++;
17//             else
18//                 right--;
19//         }
20//         return maxx;
21
22//     }
23// }
24
25
26
27
28
29
30
31
32
33
34
35
36
37
38
39
40
41
42
43
44
45
46class Solution {
47    public int maxArea(int[] height) {
48        // int n = height.length;
49        // int left = 0;
50        // int right = n-1;
51        // int max = Integer.MIN_VALUE;
52
53        // while(left<right)
54        // {
55        //     int hgt = Math.min(height[left],height[right]);
56        //     int width = right - left;
57
58        //     max = Math.max(max,hgt*width);
59
60        //     if(height[left] <= height[right])
61        //     {
62        //         left++;
63        //     }
64        //     else
65        //     {
66        //         right--;
67        //     }
68        // }
69        // return max;
70
71
72
73
74
75
76
77
78
79
80
81
82
83
84
85
86
87
88
89
90
91        int n = height.length;
92        int left = 0;
93        int right = n-1;
94        int ans = 0;
95
96        while(left<=right)  //two pointer 
97        {
98            int hgt = Math.min(height[left],height[right]);
99            int width = right - left;  //how much water contains
100            int area = hgt * width;
101            
102            ans = Math.max(ans,area);
103
104            if(height[left] <= height[right])
105            {
106                left++;
107            }
108            else
109            {
110                right--;
111            }
112        }
113        return ans;
114    }
115}