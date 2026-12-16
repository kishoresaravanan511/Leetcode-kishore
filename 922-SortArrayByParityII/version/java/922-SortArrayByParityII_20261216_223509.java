// Last updated: 12/16/2026, 10:35:09 PM
1class Solution {
2    public int[] sortArrayByParityII(int[] nums) {
3        
4        Arrays.sort(nums);
5        int n = nums.length;
6
7        int i=0;
8        int j=1;
9        while(i<n && j<n)
10        {
11            if(nums[i]%2==0)
12            {
13                i+=2;
14            }
15            else if(nums[j]%2!=0)
16            {
17                j+=2;
18            }
19            else
20            {
21                int temp = nums[i];
22                nums[i] = nums[j];
23                nums[j] = temp;
24
25                i+=2;
26                j+=2;
27            }
28        }
29        return nums;
30    }
31}