// Last updated: 12/10/2026, 10:03:25 PM
1class Solution {
2    public List<Integer> targetIndices(int[] nums, int target) {
3        int n = nums.length;
4        List<Integer> l = new ArrayList<>();
5        // Arrays.sort(nums);
6        // int low = 0;
7        // int high = n-1;
8        // for(int i=0;i<n;i++)
9        // {
10        //     if(nums[i] == target)
11        //     {
12        //         l.add(i);
13        //     }
14        // }
15        // return l;
16
17//optimized 
18        int less = 0;
19        int equal = 0;
20        for(int x : nums)
21        {
22            if(x < target)  less++;
23            else if(x == target) equal++;
24        }
25        for(int i=0;i<equal;i++)
26        {
27            l.add(less+i);
28        }
29        return l;
30    }
31}