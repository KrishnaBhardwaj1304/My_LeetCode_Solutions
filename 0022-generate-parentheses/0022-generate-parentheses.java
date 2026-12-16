class Solution {
    public List<String> generateParenthesis(int n) {
        int open = n;
        int close = n;
        List<String> ans = new ArrayList<>();
        
        bracket(open , close , ans , "");
        return ans;
        
    }

    public void bracket(int open , int close , List<String> ans , String temp){
        if(open == 0 && close == 0){
            ans.add(temp);
            return ;
        }
        if(open == close){
            
            bracket(open - 1 , close , ans , temp+'(');
        }
        else if(open == 0){
            bracket(open , close - 1 , ans , temp+')');
            
        }
        else{
            bracket(open - 1 , close , ans , temp+'(');
            
            bracket(open , close - 1 , ans , temp+')');
            
        }

    }
}