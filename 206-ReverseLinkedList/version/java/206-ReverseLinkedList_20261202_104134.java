// Last updated: 12/2/2026, 10:41:34 AM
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
12    public ListNode reverseList(ListNode head) {
13        ListNode prev = null;
14        ListNode next = null;
15        ListNode curr = head;
16        while(curr!=null)
17        {
18            next = curr.next;   //store next node
19            curr.next = prev;   //reverse link
20            prev = curr;  //move forward
21            curr = next;  //move forward
22        }
23        return prev;   //return new head node.
24    }
25}