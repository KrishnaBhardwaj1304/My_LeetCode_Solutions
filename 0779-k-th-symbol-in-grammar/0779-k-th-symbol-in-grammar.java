class Solution {
    public int kthGrammar(int n, int k) {
        if(k == 1)return 0;

        int currColl = (int) Math.pow(2 , n - 1);
        int prevColl = currColl / 2;

        if(prevColl < k){
             return 1 - kthGrammar(n - 1 , k - prevColl);
        }
        else{
            return kthGrammar(n - 1 , k);
        }
    }
}