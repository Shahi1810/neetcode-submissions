class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        backtrack(nums, 0, new ArrayList<>());
        return res;
    }
    private void backtrack(int[] nums, int i, List<Integer> ls){
        res.add(new ArrayList<>(ls));

        for(int j=i;j<nums.length;j++){
            if(j>i && nums[j]==nums[j-1]) continue;

            ls.add(nums[j]);
            backtrack(nums,j+1,ls);
            ls.remove(ls.size()-1);
        }
    }
}
