
class Solution {
       ArrayList<Integer> ans;
    public Solution(ListNode head) {
    ans  = new ArrayList<>();

        ListNode temp = head;
        while(temp != null){
            ans.add(temp.val);
            temp = temp.next;
        }
    }
    
    public int getRandom() {
        int n = ans.size();
        int random_idx = (int)(Math.random()*n); 
        return ans.get(random_idx);
    }
    
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(head);
 * int param_1 = obj.getRandom();
 */