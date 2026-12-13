class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] res = new ListNode[k];
        int n = 0;
        ListNode temp = head;
        while(temp!=null){
            n++;
            temp = temp.next;
        }
        int splitSize = n/k;
        int remainSize = n%k;

        ListNode newTemp = head,
        prev = null;

        for(int i = 0;i<k;i++){
            ListNode ans = newTemp;
            int size = splitSize;
            if(remainSize > 0){
                size++;
                remainSize--;
            }
            int j = 0;
            while(j<size){
                prev = newTemp;
                newTemp = newTemp.next;
                j++;
            }
            if(prev!=null){
                prev.next = null;
            }
            res[i] =  ans;
        }
        return res;
    }
}