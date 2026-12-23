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
    public ListNode oddEvenList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        ArrayList<Integer> List = new ArrayList<>();
        ListNode temp =head;
        while(head!=null){
            List.add(head.val);
            if (head.next==null){
                break;
            }
            head=head.next.next;
        }
        ListNode cur = temp.next;
        while(cur!=null){
            List.add(cur.val);
            if(cur.next==null){
                break;
            }
            cur = cur.next.next;
        }
        cur = temp;
        for(int i = 0;i<List.size();i++){
            cur.val = List.get(i);
            cur=cur.next;
        }
        return temp;
       
       
       }
       
       
        
    }
