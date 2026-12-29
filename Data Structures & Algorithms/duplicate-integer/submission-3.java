class Solution {
    //using hashset solutions
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for(int num : nums){
            if(seen.contains(num)){
                return true;
                }
                seen.add(num);
        }
        return false;
    }
}