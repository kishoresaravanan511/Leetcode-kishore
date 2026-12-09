// Last updated: 12/9/2026, 9:57:19 PM
class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
      for(int i=0;i<n/2+1;i++)
      {
        if(s.charAt(i)==s.charAt(n-i-1))
        {
            return i;
            
        }
      }
      return -1;
    }
}