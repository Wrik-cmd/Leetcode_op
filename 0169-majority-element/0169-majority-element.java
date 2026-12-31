class Solution {
    public int majorityElement(int[] nums) {
        int c=0;int cand=0;
        for(int i:nums){
            if(c==0) cand=i;
            if(cand==i)c--;
            else c++;
        }
        return cand;
    }
}