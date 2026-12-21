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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp=head;
        int size=0;
        while(temp!=null){
            size++;
            temp=temp.next;
            
        }
        temp=head;
        if(size==0){
            return null;
        }
        
        if(size==n){
            head=head.next;
            return head;
        }
        int position=size-n;
        
        for(int i=1;i<position;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        return head;
    }
}