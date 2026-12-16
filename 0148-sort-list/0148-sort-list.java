
class Solution {

    public ListNode getMid(ListNode head) {

        ListNode slow = head;
        ListNode fast = head.next;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public ListNode sortList(ListNode head) {

        // Base case
        if(head == null || head.next == null) {
            return head;
        }

        // Find middle
        ListNode mid = getMid(head);

        // Divide into two halves
        ListNode rightHead = mid.next;
        mid.next = null;

        // Recursively sort both halves
        ListNode newleft = sortList(head);
        ListNode newRight = sortList(rightHead);

        // Merge both sorted lists
        return merge(newleft, newRight);
    }

    public ListNode merge(ListNode list1, ListNode list2) {

        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;

        while(list1 != null && list2 != null) {

            if(list1.val <= list2.val) {
                temp.next = list1;
                list1 = list1.next;
            }
            else {
                temp.next = list2;
                list2 = list2.next;
            }

            temp = temp.next;
        }

        if(list1 != null) {
            temp.next = list1;
        }

        if(list2 != null) {
            temp.next = list2;
        }

        return dummy.next;
    }
}
