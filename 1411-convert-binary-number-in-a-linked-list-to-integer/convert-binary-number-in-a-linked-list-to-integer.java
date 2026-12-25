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
    public int getDecimalValue(ListNode head) {
        int list_length = 0;

        ListNode temp = head;

        //count length of arr
        while (temp != null) {
            list_length++;
            temp = temp.next;
        }

        int arr[] = new int[list_length];
        int i = 0;
        temp = head;

        //travers
        while (temp != null) {
            arr[i++] = temp.val;
            temp = temp.next;
        }

        int sum = 0;
        int k = 0;
        for (int j = i - 1; j >= 0; j--) {
            sum += (arr[j] * (int) Math.pow(2, k));
            k++;
        }

        return sum;
    }
}