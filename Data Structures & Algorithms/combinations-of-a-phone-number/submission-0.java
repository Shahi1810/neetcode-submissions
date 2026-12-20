class Solution {
    private List<String> res = new ArrayList<>();
    private String[] dTC = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        if(digits.isEmpty()) return res;

        dfs(0,"",digits);
        return res;
    }

    private void dfs(int i, String cur, String digits){
        if(cur.length()==digits.length()){
            res.add(cur);
            return;
        }

        String chars = dTC[digits.charAt(i)-'0'];
        for(char c : chars.toCharArray()){
            dfs(i+1,cur+c,digits);
        }
    }
}
