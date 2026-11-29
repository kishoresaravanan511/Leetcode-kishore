// Last updated: 11/29/2026, 11:57:48 PM
1class Solution {
2    public boolean containsNearbyDuplicate(int[] nums, int k) {
3        int n = nums.length;
4        Set<Integer> s = new HashSet<>();
5
6        for(int i=0;i<n;i++)
7        {
8            if(s.contains(nums[i]))
9            {
10                return true;
11            }
12            //anyway store the curr element.
13            s.add(nums[i]);
14
15            if(s.size()>k) //fixed
16            {
17                s.remove(nums[i-k]);
18            }
19        }
20        return false;
21    }
22}