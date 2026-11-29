// Last updated: 11/30/2026, 12:37:10 AM
1class Solution {
2    public double findMaxAverage(int[] nums, int k) {
3        int sum=0;
4        
5        for(int i=0;i<k;i++){
6            sum+=nums[i];
7        }
8        int avg=sum;
9        for(int i=k;i<nums.length;i++){
10            sum+=nums[i];
11            sum-=nums[i-k];
12            avg=Math.max(avg,sum);
13        }
14        return (double)avg/k;
15    }
16}