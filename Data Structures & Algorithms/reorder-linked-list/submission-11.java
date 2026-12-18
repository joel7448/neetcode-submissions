/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public void reorderList(ListNode head) {
        if(head == null || head.next == null) return;

        Stack<ListNode> s = new Stack<>();
        
        ListNode curr = head;
        while(curr != null)
        {
            s.add(curr); // [2, 4, 6]
            curr = curr.next;
            
        }
        int size = s.size() ;
        int half = size / 2;
        curr = head; // []
        for(int i = 0; i < half; i++)
        {
             ListNode adj = s.pop(); // 3
            ListNode temp = curr.next; // 2
            curr.next = adj; // 1 --> 3
            adj.next = temp; // 3 ---> 2

            curr = temp;
        }
            
           

        
        curr.next = null;
     
        
    }
}
