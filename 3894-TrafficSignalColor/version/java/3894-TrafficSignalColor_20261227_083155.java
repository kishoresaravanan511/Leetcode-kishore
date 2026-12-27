// Last updated: 12/27/2026, 8:31:55 AM
1class Solution {
2    public String trafficSignal(int timer) {
3        if(timer == 0)  return "Green";
4        else if(timer == 30)    return "Orange";
5        else if(30 < timer && timer <= 90) return "Red";
6
7        return "Invalid";
8
9    }
10}