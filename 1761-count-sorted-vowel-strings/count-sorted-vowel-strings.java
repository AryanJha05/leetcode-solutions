class Solution {
    
    public int backtrack(int idx, int n){
        if(n == 0) return 1;

        int cnt = 0;

        for(int i = idx; i < 5; i++) cnt += backtrack(i, n - 1);

        return cnt;
    }
    public int countVowelStrings(int n) {
        return backtrack(0, n);
    }
} 