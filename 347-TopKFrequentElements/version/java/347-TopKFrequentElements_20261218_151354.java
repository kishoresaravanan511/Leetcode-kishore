// Last updated: 12/18/2026, 3:13:54 PM
1class Solution {
2    public int[] topKFrequent(int[] nums, int k) {
3        // Map<Integer,Integer> m = new HashMap<>();  //for store the frequencies  - entry point
4        // for(int x : nums)
5        // {
6        //     m.put(x,m.getOrDefault(x,0)+1);
7        // }
8
9        // //why priorityqueue means , we want to find max frequency , by use of pairs
10        // PriorityQueue<Map.Entry<Integer,Integer>> pq = new PriorityQueue<>((a,b) -> Integer.compare(b.getValue(),a.getValue()));  //descending order
11
12        // for(Map.Entry<Integer,Integer> entry : m.entrySet())
13        //     pq.offer(entry);  //adding to pq
14
15        // int[] ans = new int[k];
16        // for(int i=0;i<k;i++)
17        // {
18        //     ans[i] = pq.poll().getKey();  //w.k.t poll() returns the value, here it returns the entry , in thet we print key only .
19        // }
20        // return ans;
21
22        // Map<Integer,Integer> m = new HashMap<>();
23        // for(int x:nums)
24        // {
25        //     m.put(x,m.getOrDefault(x,0)+1);
26        // }
27        // PriorityQueue<Map.Entry<Integer,Integer>> pq = new PriorityQueue<>((a,b) -> Integer.compare(b.getValue(),a.getValue()));   //each entry considered as a and b, and compare values.
28
29        // for(Map.Entry<Integer,Integer> entry : m.entrySet())
30        // {
31        //     pq.offer(entry);
32        // }
33        // int[] ans = new int[k];
34        // for(int i=0;i<k;i++)
35        // {
36        //     ans[i] = pq.poll().getKey();
37        // }
38        // return ans;
39
40         Map<Integer,Integer> m = new HashMap<>();
41        
42        for(int x : nums)
43        {
44            m.put(x,m.getOrDefault(x,0)+1);
45        }
46        Comparator<Map.Entry<Integer,Integer>> com = new Comparator<>()
47        {
48            @Override
49            public int compare(Map.Entry<Integer,Integer> a , Map.Entry<Integer,Integer> b)
50            {
51                if(a.getValue() < b.getValue())
52                {
53                    return 1;
54                }
55                else if(a.getValue() > b.getValue())
56                {
57                    return -1;
58                }
59                else 
60                {
61                    return 0;
62                }
63            }
64        };
65        PriorityQueue<Map.Entry<Integer,Integer>> pq = new PriorityQueue<>(com);
66        for(Map.Entry<Integer,Integer> entry : m.entrySet())
67        {
68            pq.offer(entry);
69        }
70        List<Integer> ans = new ArrayList<>();
71        List<Integer> l = new ArrayList<>();
72            for(int i=0;i<k;i++)
73            {
74                l.add(pq.poll().getKey());
75            }
76            for(int i : l)
77            {
78                // System.out.print(i + " ");
79                ans.add(i);
80            }
81            int[] res = new int[ans.size()];
82            for(int i=0;i<res.length;i++)
83            {
84                res[i] = ans.get(i);
85            }
86            return res;
87    }
88}