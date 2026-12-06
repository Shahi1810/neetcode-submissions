class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> permute(int[] nums) {
        res = new ArrayList<>();
        backtrack(nums, new ArrayList<>(), new boolean[nums.length]);
        return res;
    }

    private void backtrack(int[] nums, List<Integer> ls, boolean[] pick){
        if(ls.size()==nums.length){
            res.add(new ArrayList<>(ls));
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(!pick[i]){
                ls.add(nums[i]);
                pick[i]=true;
                backtrack(nums,ls,pick);
                ls.remove(ls.size()-1);
                pick[i]=false;
            }
        }
    }
}
