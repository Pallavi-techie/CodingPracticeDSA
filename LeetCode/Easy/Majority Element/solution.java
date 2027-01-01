class Solution {
    public int majorityElement(int[] nums) {
        int candidate = 0;
        int balance = 0;
 
        for (int value : nums) {
            // A zero balance means the processed values have all been paired off.
            if (balance == 0) {
                candidate = value;
            }
 
            // A mismatch cancels one unmatched copy of the candidate.
            if (value == candidate) {
                balance++;
            } else {
                balance--;
            }
        }
 
        return candidate;
    }
}
 