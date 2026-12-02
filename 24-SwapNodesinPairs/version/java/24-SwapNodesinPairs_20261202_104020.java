// Last updated: 12/2/2026, 10:40:20 AM
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public ListNode swapPairs(ListNode head) {
13        if(head == null) 
14            return head;
15        
16        ListNode dummy = new ListNode();
17        dummy.next = head;
18        ListNode prev = dummy;
19        
20        //we require minimum two nodes for swap pairs
21        while(prev.next != null && prev.next.next != null)
22        {
23            ListNode first = prev.next;
24            ListNode second = prev.next.next;
25            first.next = second.next;
26            second.next = first;
27            prev.next = second;
28
29            prev = first;  //move forward
30        }
31        return dummy.next; //final head ,after swapped
32    }
33}