// Last updated: 12/6/2026, 10:58:55 PM
1class Solution {
2    int calculate(int a,int b,String ch)
3    {
4        int ans = 0;
5        switch(ch)
6        {
7            case "+":
8                ans = a+b;
9                break;
10            case "-":  //noteable for postfix expressions
11                ans = b-a;
12                break;
13            case "*":
14                ans = a*b;
15                break;
16            case "/":  //noteable for postfix expressions.
17                ans = b/a;
18                break;
19        }
20        return ans;
21    }
22    public int evalRPN(String[] tokens) {
23        Stack<Integer> st = new Stack<>();
24
25        for(String str : tokens)
26        {
27            if(str.equals("+") || str.equals("-") || str.equals("*") || str.equals("/"))
28            {
29                int a = st.pop();  //pop() returns popped element.
30                int b = st.pop();
31                int ans = calculate(a,b,str);
32                st.push(ans);
33            }
34            else
35            {
36                st.push(Integer.parseInt(str));
37            }
38        }
39        return st.peek();
40    }
41}