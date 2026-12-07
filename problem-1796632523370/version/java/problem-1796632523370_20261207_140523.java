// Last updated: 12/7/2026, 2:05:23 PM
1class Solution {
2    public boolean isValid(String s) {
3        Stack<Character> st = new Stack<>();
4        for(char c : s.toCharArray())
5        { 
6            if(c == '(' || c == '{' || c == '[')
7            {
8                st.push(c);
9            }
10            else
11            {
12                if(!st.isEmpty())
13                {
14                    char top = st.pop();
15                    if(!hasPair(top,c))
16                    {
17                        return false;
18                    }
19                }
20                else
21                {
22                    return false;
23                }
24            }
25        }
26        return st.isEmpty();
27    }
28    private boolean hasPair(char c , char c1 )
29    {
30        if(!((c=='(' && c1 == ')') || (c=='{' && c1=='}') || (c=='[' && c1==']')))
31        {
32            return false;
33        }  
34        return true;
35    }
36}