class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res=new ArrayList<>();
        StringBuilder stack = new StringBuilder();

        backtrack(n,0,0,stack,res);
        return res;
    }

    private void backtrack(int n, int closeN, int openN, StringBuilder stack, List<String> res){
        if(openN == n && closeN == n){
            res.add(stack.toString());
            return;
        }

        if(openN<n){
            stack.append('(');
            backtrack(n,closeN,openN+1,stack,res);
            stack.deleteCharAt(stack.length()-1);
        }


        if(closeN<openN){
            stack.append(')');
            backtrack(n,closeN+1,openN,stack,res);
            stack.deleteCharAt(stack.length()-1);
        }
    }
}
