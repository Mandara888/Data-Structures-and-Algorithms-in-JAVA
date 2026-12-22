public class LEETCODE_24{
    public class ListNode {
      int val;
      ListNode next;
      ListNode(int x) {
          val = x;
          next = null;
      }
  }
   public ListNode swapPairs(ListNode head) {
      
        ListNode dummy=new ListNode(0,head);
          ListNode cur=head,prev=dummy;

       while(cur != null && cur.next != null){
            ListNode thirdNode=cur.next.next;
            ListNode secondNode=cur.next;

            secondNode.next=cur;
            prev.next=secondNode;
            cur.next=thirdNode;

            prev=cur;
            cur=thirdNode;
       } 
       return dummy.next;
    }
}