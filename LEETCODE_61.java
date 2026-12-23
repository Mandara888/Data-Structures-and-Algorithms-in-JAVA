public class LEETCODE_61{
     public class ListNode {
      int val;
      ListNode next;
      ListNode(int x) {
          val = x;
          next = null;
      }
  }
        public ListNode rotateRight(ListNode head, int k) {
        if(head == null){return head;}
        ListNode dummy=head;
        int length=1;
        while(dummy.next != null){
            dummy=dummy.next;
            length++;
        }
        int position=k%length;
        if(position==0){return head;}
        ListNode current=head;
        for(int i=0;i<length-position-1;i++){
            current=current.next;
        }
        ListNode newhead=current.next;
        current.next=null;
        dummy.next=head;
        return newhead;
    }
}